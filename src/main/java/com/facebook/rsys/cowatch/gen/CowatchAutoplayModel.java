package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchAutoplayModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(0);
    public static long sMcfTypeId;
    public final String actorId;
    public final CowatchAutoplaySimpleModel autoplay;
    public final String autoplayActionId;
    public final CowatchMediaInfoModel contentInfo;
    public final boolean needsUpdatePeer;
    public final String sourceMediaId;
    public final String sourceMediaSource;

    public CowatchAutoplayModel(String str, String str2, String str3, String str4, CowatchAutoplaySimpleModel cowatchAutoplaySimpleModel, CowatchMediaInfoModel cowatchMediaInfoModel, boolean z) {
        AbstractC165607oQ.A1W(z);
        this.sourceMediaId = str;
        this.sourceMediaSource = str2;
        this.autoplayActionId = str3;
        this.actorId = str4;
        this.autoplay = cowatchAutoplaySimpleModel;
        this.contentInfo = cowatchMediaInfoModel;
        this.needsUpdatePeer = z;
    }

    public static native CowatchAutoplayModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAutoplayModel) {
                CowatchAutoplayModel cowatchAutoplayModel = (CowatchAutoplayModel) obj;
                String str = this.sourceMediaId;
                String str2 = cowatchAutoplayModel.sourceMediaId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.sourceMediaSource;
                    String str4 = cowatchAutoplayModel.sourceMediaSource;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    String str5 = this.autoplayActionId;
                    String str6 = cowatchAutoplayModel.autoplayActionId;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                    String str7 = this.actorId;
                    String str8 = cowatchAutoplayModel.actorId;
                    if (str7 == null) {
                        if (str8 != null) {
                            return false;
                        }
                    } else if (str7.equals(str8)) {
                    }
                    CowatchAutoplaySimpleModel cowatchAutoplaySimpleModel = this.autoplay;
                    CowatchAutoplaySimpleModel cowatchAutoplaySimpleModel2 = cowatchAutoplayModel.autoplay;
                    if (cowatchAutoplaySimpleModel == null) {
                        if (cowatchAutoplaySimpleModel2 != null) {
                            return false;
                        }
                    } else if (cowatchAutoplaySimpleModel.equals(cowatchAutoplaySimpleModel2)) {
                    }
                    CowatchMediaInfoModel cowatchMediaInfoModel = this.contentInfo;
                    CowatchMediaInfoModel cowatchMediaInfoModel2 = cowatchAutoplayModel.contentInfo;
                    if (cowatchMediaInfoModel == null) {
                        if (cowatchMediaInfoModel2 != null) {
                            return false;
                        }
                    } else if (cowatchMediaInfoModel.equals(cowatchMediaInfoModel2)) {
                    }
                    if (this.needsUpdatePeer == cowatchAutoplayModel.needsUpdatePeer) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((527 + C18P.A05(this.sourceMediaId)) * 31) + C18P.A05(this.sourceMediaSource)) * 31) + C18P.A05(this.autoplayActionId)) * 31) + C18P.A05(this.actorId)) * 31) + AnonymousClass001.A00(this.autoplay)) * 31) + AbstractC93734aB.A02(this.contentInfo)) * 31) + (this.needsUpdatePeer ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAutoplayModel{sourceMediaId=");
        sbA0k.append(this.sourceMediaId);
        sbA0k.append(",sourceMediaSource=");
        sbA0k.append(this.sourceMediaSource);
        sbA0k.append(",autoplayActionId=");
        sbA0k.append(this.autoplayActionId);
        sbA0k.append(AbstractC165597oP.A00(122));
        sbA0k.append(this.actorId);
        sbA0k.append(",autoplay=");
        sbA0k.append(this.autoplay);
        sbA0k.append(",contentInfo=");
        sbA0k.append(this.contentInfo);
        sbA0k.append(",needsUpdatePeer=");
        return AbstractC165647oU.A0c(sbA0k, this.needsUpdatePeer);
    }
}
