package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class ShapeOfFeedCommandData {
    public static InterfaceC881448s CONVERTER = S1J.A00(71);
    public static long sMcfTypeId;
    public final String feedRankingQuery;

    public ShapeOfFeedCommandData(String str) {
        this.feedRankingQuery = str;
    }

    public static native ShapeOfFeedCommandData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ShapeOfFeedCommandData) {
                String str = this.feedRankingQuery;
                String str2 = ((ShapeOfFeedCommandData) obj).feedRankingQuery;
                if (str != null ? !str.equals(str2) : str2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + C18P.A05(this.feedRankingQuery);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("ShapeOfFeedCommandData{feedRankingQuery=", this.feedRankingQuery, "}");
    }
}
