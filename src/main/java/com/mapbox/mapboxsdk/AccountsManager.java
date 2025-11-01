package com.mapbox.mapboxsdk;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.mapbox.android.accounts.p125v1.MapboxAccounts;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.log.Logger;
import p000X.AbstractC50865Og0;

/* loaded from: classes10.dex */
public class AccountsManager {
    public static final String PREFERENCE_TIMESTAMP = "com.mapbox.mapboxsdk.accounts.timestamp";
    public static final String PREFERENCE_USER_ID = "com.mapbox.mapboxsdk.accounts.userid";
    public static final String TAG = "Mbgl-AccountsManager";
    public boolean isManaged;
    public SharedPreferences sharedPreferences;
    public String skuToken;
    public long timestamp;

    public AccountsManager(SharedPreferences sharedPreferences, boolean z) {
        this.sharedPreferences = sharedPreferences;
        this.isManaged = z;
        initialize();
    }

    private String generateSkuToken(String str) {
        return MapboxAccounts.obtainMapsSkuUserToken(str);
    }

    private String generateUserId() {
        return MapboxAccounts.obtainEndUserId();
    }

    public static long getNow() {
        return System.currentTimeMillis();
    }

    private SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = AbstractC50865Og0.A0M().getSharedPreferences(MapboxConstants.MAPBOX_SHARED_PREFERENCES, 0);
        this.sharedPreferences = sharedPreferences2;
        return sharedPreferences2;
    }

    private void initialize() {
        retrieveSkuTokenAndTimestamp();
        if (this.isManaged) {
            validateRotation(validateUserId());
        }
    }

    public static boolean isExpired(long j, long j2) {
        return j - j2 > 3600000;
    }

    private boolean isSkuTokenManaged() {
        boolean z = true;
        try {
            Bundle bundle = ((PackageItemInfo) retrieveApplicationInfo()).metaData;
            if (bundle == null) {
                return true;
            }
            z = bundle.getBoolean(MapboxConstants.KEY_META_DATA_MANAGE_SKU_TOKEN, true);
            return z;
        } catch (Exception e) {
            Logger.m432e(TAG, "Failed to read the package metadata: ", e);
            return z;
        }
    }

    private long persistRotation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putLong(PREFERENCE_TIMESTAMP, jCurrentTimeMillis);
        editorEdit.putString(MapboxConstants.KEY_PREFERENCE_SKU_TOKEN, str);
        editorEdit.apply();
        return jCurrentTimeMillis;
    }

    private ApplicationInfo retrieveApplicationInfo() {
        return AbstractC50865Og0.A0M().getPackageManager().getApplicationInfo(AbstractC50865Og0.A0M().getPackageName(), 128);
    }

    private void retrieveSkuTokenAndTimestamp() {
        SharedPreferences sharedPreferences = getSharedPreferences();
        this.skuToken = sharedPreferences.getString(MapboxConstants.KEY_PREFERENCE_SKU_TOKEN, "");
        this.timestamp = sharedPreferences.getLong(PREFERENCE_TIMESTAMP, 0L);
    }

    private void validateRotation(String str) {
        if (TextUtils.isEmpty(this.skuToken) || this.timestamp == 0) {
            String strObtainMapsSkuUserToken = MapboxAccounts.obtainMapsSkuUserToken(str);
            this.skuToken = strObtainMapsSkuUserToken;
            this.timestamp = persistRotation(strObtainMapsSkuUserToken);
        }
    }

    private String validateUserId() {
        String string = getSharedPreferences().getString(PREFERENCE_USER_ID, "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strObtainEndUserId = MapboxAccounts.obtainEndUserId();
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putString(PREFERENCE_USER_ID, strObtainEndUserId);
        editorEdit.apply();
        return strObtainEndUserId;
    }

    public String getSkuToken() {
        if (!this.isManaged) {
            this.skuToken = getSharedPreferences().getString(MapboxConstants.KEY_PREFERENCE_SKU_TOKEN, "");
        } else if (isExpired()) {
            String strObtainMapsSkuUserToken = MapboxAccounts.obtainMapsSkuUserToken(getSharedPreferences().getString(PREFERENCE_USER_ID, ""));
            this.skuToken = strObtainMapsSkuUserToken;
            this.timestamp = persistRotation(strObtainMapsSkuUserToken);
        }
        return this.skuToken;
    }

    public AccountsManager() {
        this.isManaged = isSkuTokenManaged();
        initialize();
    }

    private boolean isExpired() {
        return isExpired(System.currentTimeMillis(), this.timestamp);
    }
}
