package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class CowatchLoggingModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(10);
    public static long sMcfTypeId;
    public final int action;
    public final Map extraInfo;
    public final String source;
    public final String trace;
    public final String videoId;

    public CowatchLoggingModel(int i, String str, String str2, String str3, Map map) {
        C1RM.A00(Integer.valueOf(i));
        this.action = i;
        this.source = str;
        this.trace = str2;
        this.videoId = str3;
        this.extraInfo = map;
    }

    public static native CowatchLoggingModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchLoggingModel) {
                CowatchLoggingModel cowatchLoggingModel = (CowatchLoggingModel) obj;
                if (this.action == cowatchLoggingModel.action) {
                    String str = this.source;
                    String str2 = cowatchLoggingModel.source;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.trace;
                        String str4 = cowatchLoggingModel.trace;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.videoId;
                        String str6 = cowatchLoggingModel.videoId;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        Map map = this.extraInfo;
                        Map map2 = cowatchLoggingModel.extraInfo;
                        if (map == null) {
                            if (map2 != null) {
                                return false;
                            }
                        } else if (map.equals(map2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = (((((((527 + this.action) * 31) + C18P.A05(this.source)) * 31) + C18P.A05(this.trace)) * 31) + C18P.A05(this.videoId)) * 31;
        Map map = this.extraInfo;
        return iA05 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchLoggingModel{action=");
        sbA0k.append(this.action);
        sbA0k.append(",source=");
        sbA0k.append(this.source);
        sbA0k.append(",trace=");
        sbA0k.append(this.trace);
        sbA0k.append(",videoId=");
        sbA0k.append(this.videoId);
        sbA0k.append(",extraInfo=");
        return AbstractC165637oT.A0v(this.extraInfo, sbA0k);
    }
}
