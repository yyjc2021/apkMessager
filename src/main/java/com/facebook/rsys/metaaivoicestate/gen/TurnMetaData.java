package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class TurnMetaData {
    public static InterfaceC881448s CONVERTER = S1J.A00(73);
    public static long sMcfTypeId;
    public final Long endOfUserSpeechNtp;
    public final String integrityFailure;
    public final Boolean isRambleModeCreateIntentDetected;
    public final ArrayList postIds;
    public final Long startOfUserInterruptNtp;
    public final Long startOfUserSpeechNtp;
    public final String turnUuid;

    public TurnMetaData(String str, Long l, Long l2, String str2, Long l3, ArrayList arrayList, Boolean bool) {
        C1RM.A00(str);
        this.turnUuid = str;
        this.startOfUserSpeechNtp = l;
        this.endOfUserSpeechNtp = l2;
        this.integrityFailure = str2;
        this.startOfUserInterruptNtp = l3;
        this.postIds = arrayList;
        this.isRambleModeCreateIntentDetected = bool;
    }

    public static native TurnMetaData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TurnMetaData) {
                TurnMetaData turnMetaData = (TurnMetaData) obj;
                if (this.turnUuid.equals(turnMetaData.turnUuid)) {
                    Long l = this.startOfUserSpeechNtp;
                    Long l2 = turnMetaData.startOfUserSpeechNtp;
                    if (l != null ? l.equals(l2) : l2 == null) {
                        Long l3 = this.endOfUserSpeechNtp;
                        Long l4 = turnMetaData.endOfUserSpeechNtp;
                        if (l3 == null) {
                            if (l4 != null) {
                                return false;
                            }
                        } else if (l3.equals(l4)) {
                        }
                        String str = this.integrityFailure;
                        String str2 = turnMetaData.integrityFailure;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        Long l5 = this.startOfUserInterruptNtp;
                        Long l6 = turnMetaData.startOfUserInterruptNtp;
                        if (l5 == null) {
                            if (l6 != null) {
                                return false;
                            }
                        } else if (l5.equals(l6)) {
                        }
                        ArrayList arrayList = this.postIds;
                        ArrayList arrayList2 = turnMetaData.postIds;
                        if (arrayList == null) {
                            if (arrayList2 != null) {
                                return false;
                            }
                        } else if (arrayList.equals(arrayList2)) {
                        }
                        Boolean bool = this.isRambleModeCreateIntentDetected;
                        Boolean bool2 = turnMetaData.isRambleModeCreateIntentDetected;
                        if (bool == null) {
                            if (bool2 != null) {
                                return false;
                            }
                        } else if (bool.equals(bool2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((AnonymousClass001.A04(this.turnUuid, 527) + AnonymousClass001.A00(this.startOfUserSpeechNtp)) * 31) + AnonymousClass001.A00(this.endOfUserSpeechNtp)) * 31) + C18P.A05(this.integrityFailure)) * 31) + AnonymousClass001.A00(this.startOfUserInterruptNtp)) * 31) + AnonymousClass001.A00(this.postIds)) * 31) + AbstractC93734aB.A02(this.isRambleModeCreateIntentDetected);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TurnMetaData{turnUuid=");
        sbA0k.append(this.turnUuid);
        sbA0k.append(",startOfUserSpeechNtp=");
        sbA0k.append(this.startOfUserSpeechNtp);
        sbA0k.append(",endOfUserSpeechNtp=");
        sbA0k.append(this.endOfUserSpeechNtp);
        sbA0k.append(",integrityFailure=");
        sbA0k.append(this.integrityFailure);
        sbA0k.append(",startOfUserInterruptNtp=");
        sbA0k.append(this.startOfUserInterruptNtp);
        sbA0k.append(",postIds=");
        sbA0k.append(this.postIds);
        sbA0k.append(",isRambleModeCreateIntentDetected=");
        return AbstractC165637oT.A0v(this.isRambleModeCreateIntentDetected, sbA0k);
    }
}
