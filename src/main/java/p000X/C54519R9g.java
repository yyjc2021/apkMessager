package p000X;

import android.util.ArrayMap;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* renamed from: X.R9g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54519R9g implements InterfaceC50486OUy {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;

    public C54519R9g(FbUserSession fbUserSession, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, long j) {
        this.A0D = str;
        this.A09 = str2;
        this.A0C = str3;
        this.A0B = str4;
        this.A04 = str5;
        this.A05 = str6;
        this.A08 = str7;
        this.A0E = str8;
        this.A07 = str9;
        this.A03 = str10;
        this.A0A = str11;
        this.A06 = str12;
        this.A02 = fbUserSession;
        this.A00 = i;
        this.A01 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ba A[ADDED_TO_REGION] */
    @Override // p000X.InterfaceC50486OUy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        boolean z;
        boolean z2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Float fValueOf;
        Integer numValueOf4;
        Integer numValueOf5;
        C139446fu c139446fu;
        int i;
        short s;
        Set set = (Set) obj;
        C24750yX.A0G(set, 0);
        boolean zContains = set.contains(Pf2.A0S);
        boolean zContains2 = set.contains(Pf2.A0N);
        if (set.contains(Pf2.A0Q)) {
            z = set.contains(Pf2.A0T);
        }
        if (set.contains(Pf2.A0R)) {
            z2 = set.contains(Pf2.A0U);
        }
        boolean zContains3 = set.contains(Pf2.A0O);
        boolean zContains4 = set.contains(Pf2.A0P);
        C139426fs c139426fs = C139426fs.A07;
        String str = this.A0D;
        String str2 = this.A09;
        String str3 = this.A0C;
        String str4 = this.A0B;
        String str5 = this.A04;
        String str6 = this.A05;
        String str7 = this.A08;
        String str8 = this.A0E;
        String str9 = this.A07;
        String str10 = this.A03;
        String str11 = this.A0A;
        String str12 = this.A06;
        ArrayMap arrayMap = new ArrayMap();
        Object objInvoke = -1;
        Object objInvoke2 = objInvoke;
        try {
            objInvoke2 = C55257Re8.A00.invoke(str4);
        } catch (NumberFormatException | IllegalArgumentException unused) {
        }
        int iA01 = AnonymousClass001.A01(objInvoke2);
        Object objInvoke3 = false;
        try {
            objInvoke3 = C55255Re6.A00.invoke(str2);
        } catch (NumberFormatException | IllegalArgumentException unused2) {
        }
        Object objInvoke4 = objInvoke;
        try {
            objInvoke4 = C55254Re5.A00.invoke(str7);
        } catch (NumberFormatException | IllegalArgumentException unused3) {
        }
        int iA012 = AnonymousClass001.A01(objInvoke4);
        Object objInvoke5 = objInvoke;
        try {
            objInvoke5 = Re9.A00.invoke(str8);
        } catch (NumberFormatException | IllegalArgumentException unused4) {
        }
        int iA013 = AnonymousClass001.A01(objInvoke5);
        Re4 re4 = Re4.A00;
        Object objValueOf = Float.valueOf(-1.0f);
        try {
            objValueOf = re4.invoke(str9);
        } catch (NumberFormatException | IllegalArgumentException unused5) {
        }
        float fA00 = C18N.A00(objValueOf);
        Object objInvoke6 = objInvoke;
        try {
            objInvoke6 = C55253Re3.A00.invoke(str10);
        } catch (NumberFormatException | IllegalArgumentException unused6) {
        }
        int iA014 = AnonymousClass001.A01(objInvoke6);
        try {
            objInvoke = C55256Re7.A00.invoke(str11);
        } catch (NumberFormatException | IllegalArgumentException unused7) {
        }
        int iA015 = AnonymousClass001.A01(objInvoke);
        String str13 = "FAIL";
        if (z2) {
            str13 = "SUCCESS";
            arrayMap.put("STATUS_VIDEO", str13);
            if (str3.length() > 0) {
                arrayMap.put("QUALITY_LABEL", str3);
            }
            numValueOf = Integer.valueOf(iA01);
            if (iA01 != -1 && numValueOf != null) {
                arrayMap.put("PREFETCH_BYTES_VIDEO", numValueOf);
            }
            if (str5.length() > 0) {
                arrayMap.put("CODEC_VIDEO", str5);
            }
            if (str6.length() > 0) {
                arrayMap.put("CONTAINER_MIME_TYPE_VIDEO", str6);
            }
            numValueOf2 = Integer.valueOf(iA012);
            if (iA012 != -1 && numValueOf2 != null) {
                arrayMap.put("HEIGHT_VIDEO", numValueOf2);
            }
            numValueOf3 = Integer.valueOf(iA013);
            if (iA013 != -1 && numValueOf3 != null) {
                arrayMap.put("WIDTH_VIDEO", numValueOf3);
            }
            fValueOf = Float.valueOf(fA00);
            if (fA00 != -1.0f && fValueOf != null) {
                arrayMap.put("FRAME_RATE_VIDEO", fValueOf);
            }
            numValueOf4 = Integer.valueOf(iA014);
            if (iA014 != -1 && numValueOf4 != null) {
                arrayMap.put("AVERAGE_BIT_RATE_VIDEO", numValueOf4);
            }
            numValueOf5 = Integer.valueOf(iA015);
            if (iA015 != -1 && numValueOf5 != null) {
                arrayMap.put("PEAK_BIT_RATE_VIDEO", numValueOf5);
            }
            if (str12.length() > 0) {
                arrayMap.put("ENCODING_TAG_VIDEO", str12);
            }
            arrayMap.put("IS_FOLLOWUP_PREFETCH", objInvoke3);
        } else if (zContains4) {
            if (zContains) {
            }
            arrayMap.put("STATUS_VIDEO", str13);
            if (str3.length() > 0) {
            }
            numValueOf = Integer.valueOf(iA01);
            if (iA01 != -1) {
            }
            if (str5.length() > 0) {
            }
            if (str6.length() > 0) {
            }
            numValueOf2 = Integer.valueOf(iA012);
            if (iA012 != -1) {
            }
            numValueOf3 = Integer.valueOf(iA013);
            if (iA013 != -1) {
            }
            fValueOf = Float.valueOf(fA00);
            if (fA00 != -1.0f) {
            }
            numValueOf4 = Integer.valueOf(iA014);
            if (iA014 != -1) {
            }
            numValueOf5 = Integer.valueOf(iA015);
            if (iA015 != -1) {
            }
            if (str12.length() > 0) {
            }
            arrayMap.put("IS_FOLLOWUP_PREFETCH", objInvoke3);
        } else {
            if (!zContains) {
                if (!zContains2) {
                    if (z) {
                        str13 = "SUCCESS";
                    } else if (zContains3) {
                    }
                    arrayMap.put("STATUS_AUDIO", str13);
                    Integer numValueOf6 = Integer.valueOf(iA01);
                    if (iA01 != -1 && numValueOf6 != null) {
                        arrayMap.put("PREFETCH_BYTES_AUDIO", numValueOf6);
                    }
                    if (str5.length() > 0) {
                        arrayMap.put("CODEC_AUDIO", str5);
                    }
                    if (str6.length() > 0) {
                        arrayMap.put("CONTAINER_MIME_TYPE_AUDIO", str6);
                    }
                    Float fValueOf2 = Float.valueOf(fA00);
                    if (fA00 != -1.0f && fValueOf2 != null) {
                        arrayMap.put("FRAME_RATE_BYTES_AUDIO", fValueOf2);
                    }
                    Integer numValueOf7 = Integer.valueOf(iA014);
                    if (iA014 != -1 && numValueOf7 != null) {
                        arrayMap.put("AVERAGE_BIT_RATE_AUDIO", numValueOf7);
                    }
                    Integer numValueOf8 = Integer.valueOf(iA015);
                    if (iA015 != -1 && numValueOf8 != null) {
                        arrayMap.put("PEAK_BIT_RATE_AUDIO", numValueOf8);
                    }
                    if (str12.length() > 0) {
                        arrayMap.put("ENCODING_TAG_AUDIO", str12);
                    }
                }
            }
            arrayMap.put("STATUS_VIDEO", str13);
            if (str3.length() > 0) {
            }
            numValueOf = Integer.valueOf(iA01);
            if (iA01 != -1) {
                arrayMap.put("PREFETCH_BYTES_VIDEO", numValueOf);
            }
            if (str5.length() > 0) {
            }
            if (str6.length() > 0) {
            }
            numValueOf2 = Integer.valueOf(iA012);
            if (iA012 != -1) {
                arrayMap.put("HEIGHT_VIDEO", numValueOf2);
            }
            numValueOf3 = Integer.valueOf(iA013);
            if (iA013 != -1) {
                arrayMap.put("WIDTH_VIDEO", numValueOf3);
            }
            fValueOf = Float.valueOf(fA00);
            if (fA00 != -1.0f) {
                arrayMap.put("FRAME_RATE_VIDEO", fValueOf);
            }
            numValueOf4 = Integer.valueOf(iA014);
            if (iA014 != -1) {
                arrayMap.put("AVERAGE_BIT_RATE_VIDEO", numValueOf4);
            }
            numValueOf5 = Integer.valueOf(iA015);
            if (iA015 != -1) {
                arrayMap.put("PEAK_BIT_RATE_VIDEO", numValueOf5);
            }
            if (str12.length() > 0) {
            }
            arrayMap.put("IS_FOLLOWUP_PREFETCH", objInvoke3);
        }
        c139426fs.A01(arrayMap, str, str2);
        if (zContains || (z && z2)) {
            c139446fu = C139426fs.A06;
            i = this.A00;
            s = 2;
        } else {
            if (!zContains2 && (!z || !zContains4)) {
                if (!zContains3) {
                    return;
                }
                if (!z2 && !zContains4) {
                    return;
                }
            }
            c139446fu = C139426fs.A06;
            i = this.A00;
            s = 3;
        }
        C139446fu.A02(c139446fu, new RunnableC54968RUy(c139446fu, i, this.A01, s));
    }
}
