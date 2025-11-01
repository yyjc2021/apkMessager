package com.facebook.pando;

import com.facebook.jni.HybridData;
import p000X.C18O;
import p000X.C18Q;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C4TQ;
import p000X.C4ZM;

/* loaded from: classes3.dex */
public final class PandoGraphQLConnectionConfig {
    public static final C4TQ Companion = new C4TQ();
    public final String connectionQueryName;
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("pando-graphql-jni");
    }

    public PandoGraphQLConnectionConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2) {
        C18Q.A0W(str, str2, str3);
        C24750yX.A0G(str4, 4);
        C18O.A1P(str6, 6, str7);
        C24750yX.A0G(str9, 9);
        C24750yX.A0G(str10, 10);
        this.connectionQueryName = str4;
        this.mHybridData = initHybridData(str, str2, str3, str4, str5 == null ? "" : str5, str6, str7, str8 == null ? "" : str8, str9, str10, z, z2);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybridData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2);

    private final native void setGeneratedPaginationQueryClientDocId(String str);

    public final void setGeneratedPaginationQueryClientDocId(C4ZM c4zm) {
        C24750yX.A0G(c4zm, 0);
        String strClientDocIdForQuery = c4zm.clientDocIdForQuery(this.connectionQueryName);
        if (strClientDocIdForQuery == null) {
            strClientDocIdForQuery = "";
        }
        setGeneratedPaginationQueryClientDocId(strClientDocIdForQuery);
    }
}
