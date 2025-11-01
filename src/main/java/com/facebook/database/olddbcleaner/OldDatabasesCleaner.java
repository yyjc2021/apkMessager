package com.facebook.database.olddbcleaner;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes4.dex */
public final class OldDatabasesCleaner {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public static final ImmutableList A05 = ImmutableList.m422of("assetdownload_db", "bookmarks.db", "dash_graphql_cache", "disk_cache_image_histories_db", "fb.db", "graphql", "newsfeed_ranking_db", "non_cached_preferences_db", "notifications.db", "pages_db", "pages_db2", "threads_db", "uploadmanager.db", "users_db", "users_db2", "zero_rating_db", "liger_recent_hosts", "composer_shortcuts_db", "matching_db");
    public static final ImmutableList A04 = ImmutableList.m415of((Object) "", (Object) "-journal", (Object) "-shm", (Object) "-wal", (Object) "-uid");
    public static final ImmutableList A03 = ImmutableList.m413of((Object) "-corrupted", (Object) ".back", (Object) ".old");

    public OldDatabasesCleaner() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = C273518x.A00(65725);
        this.A02 = C273518x.A00(65727);
    }
}
