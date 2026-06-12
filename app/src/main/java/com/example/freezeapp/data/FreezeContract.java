package com.example.freezeapp.data;

import android.net.Uri;
import android.provider.BaseColumns;

public final class FreezeContract {

    // Authority for ContentProvider
    public static final String CONTENT_AUTHORITY = "com.example.freezeapp.data.FreezeProvider";

    // Base URI
    public static final Uri BASE_CONTENT_URI = Uri.parse("content://" + CONTENT_AUTHORITY);

    // Path for Accounts table
    public static final String PATH_ACCOUNTS = "accounts";

    private FreezeContract() {}

    public static final class AccountEntry implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.withAppendedPath(BASE_CONTENT_URI, PATH_ACCOUNTS);

        public static final String TABLE_NAME = "accounts";

        public static final String COLUMN_ID = "account_id"; // Auto incremented ID
        public static final String COLUMN_NAME = "name"; // Account holder name
        public static final String COLUMN_ACCOUNT_NUMBER = "account_number"; // Account number
        public static final String COLUMN_STATUS = "status"; // Frozen/Active
    }
}
