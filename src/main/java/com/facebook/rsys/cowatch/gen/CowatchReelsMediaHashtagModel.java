package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class CowatchReelsMediaHashtagModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(11);
    public static long sMcfTypeId;
    public final String hashtagId;
    public final int length;
    public final String name;
    public final int offset;

    public CowatchReelsMediaHashtagModel(String str, String str2, int i, int i2) {
        C1RM.A00(str);
        AbstractC165627oS.A1Q(str2, i);
        C1RM.A00(Integer.valueOf(i2));
        this.hashtagId = str;
        this.name = str2;
        this.offset = i;
        this.length = i2;
    }

    public static native CowatchReelsMediaHashtagModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchReelsMediaHashtagModel) {
                CowatchReelsMediaHashtagModel cowatchReelsMediaHashtagModel = (CowatchReelsMediaHashtagModel) obj;
                if (!this.hashtagId.equals(cowatchReelsMediaHashtagModel.hashtagId) || !this.name.equals(cowatchReelsMediaHashtagModel.name) || this.offset != cowatchReelsMediaHashtagModel.offset || this.length != cowatchReelsMediaHashtagModel.length) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.name, AnonymousClass001.A04(this.hashtagId, 527)) + this.offset) * 31) + this.length;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchReelsMediaHashtagModel{hashtagId=");
        sbA0k.append(this.hashtagId);
        sbA0k.append(",name=");
        sbA0k.append(this.name);
        sbA0k.append(",offset=");
        sbA0k.append(this.offset);
        sbA0k.append(",length=");
        sbA0k.append(this.length);
        return C18O.A0n(sbA0k);
    }
}
