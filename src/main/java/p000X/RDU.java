package p000X;

import android.util.Pair;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RDU implements InterfaceC165517o7 {
    public static RDU A04;
    public QNH A00;
    public C7Z1 A01;
    public String A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:100:0x0085 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:60:0x0008, B:63:0x0010, B:66:0x001b, B:68:0x001f, B:70:0x0023, B:71:0x0025, B:88:0x004d, B:91:0x0053, B:93:0x0070, B:101:0x0088, B:103:0x0090, B:105:0x00e7, B:100:0x0085, B:96:0x0079, B:74:0x002a, B:77:0x0030, B:86:0x0045, B:80:0x0037, B:81:0x003a, B:83:0x003e, B:85:0x0042), top: B:112:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0045 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:60:0x0008, B:63:0x0010, B:66:0x001b, B:68:0x001f, B:70:0x0023, B:71:0x0025, B:88:0x004d, B:91:0x0053, B:93:0x0070, B:101:0x0088, B:103:0x0090, B:105:0x00e7, B:100:0x0085, B:96:0x0079, B:74:0x002a, B:77:0x0030, B:86:0x0045, B:80:0x0037, B:81:0x003a, B:83:0x003e, B:85:0x0042), top: B:112:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x004d A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:60:0x0008, B:63:0x0010, B:66:0x001b, B:68:0x001f, B:70:0x0023, B:71:0x0025, B:88:0x004d, B:91:0x0053, B:93:0x0070, B:101:0x0088, B:103:0x0090, B:105:0x00e7, B:100:0x0085, B:96:0x0079, B:74:0x002a, B:77:0x0030, B:86:0x0045, B:80:0x0037, B:81:0x003a, B:83:0x003e, B:85:0x0042), top: B:112:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(QQE qqe) {
        EnumC52179Pek enumC52179Pek;
        int i;
        C02M.A05("CacheInstrumentationListener.onRequestComplete", -794373886);
        try {
            C7Z1 c7z1 = this.A01;
            if (c7z1 == null) {
                i = 1664250193;
            } else if (qqe.A08) {
                i = 309019093;
            } else if (qqe.A09) {
                int i2 = qqe.A01;
                if (i2 == 0) {
                    enumC52179Pek = EnumC52179Pek.CACHE_HIT;
                } else {
                    int i3 = qqe.A00;
                    if (i3 == 0) {
                        enumC52179Pek = i2 > 0 ? EnumC52179Pek.CACHE_PARTIAL_MISS : EnumC52179Pek.CACHE_UNKNOWN;
                    } else if (i3 > 0 && i2 > 0) {
                        enumC52179Pek = EnumC52179Pek.CACHE_PARTIAL_HIT;
                    }
                }
                if (this.A03) {
                    String str = this.A02;
                    if (str == null) {
                        str = "";
                    }
                    C139526g2 c139526g2 = qqe.A0A;
                    String str2 = c139526g2.A04;
                    String strName = c139526g2.A00.name();
                    String str3 = qqe.A07;
                    String str4 = qqe.A0B;
                    long j = qqe.A03;
                    if (j >= Long.MAX_VALUE || qqe.A02 <= -1) {
                        j = qqe.A05;
                    }
                    if (j < Long.MAX_VALUE) {
                        long j2 = qqe.A02;
                        if (j2 <= -1) {
                            j2 = qqe.A04;
                        }
                        Pair pair = qqe.A06;
                        String str5 = c139526g2.A07;
                        String str6 = c139526g2.A06;
                        boolean z = c139526g2.A0B;
                        String strName2 = c139526g2.A02.name();
                        C54708RJn c54708RJn = new C54708RJn();
                        c54708RJn.mOperation = enumC52179Pek;
                        c54708RJn.mCacheName = str;
                        c54708RJn.mSourceModule = str2;
                        c54708RJn.mSubOrigin = null;
                        c54708RJn.mRequestType = strName;
                        c54708RJn.mStreamType = null;
                        c54708RJn.mKey = str3;
                        c54708RJn.mRequestedRangeStart = j;
                        c54708RJn.mRequestedRangeEnd = j2;
                        c54708RJn.mCachedRangeStart = AbstractC93734aB.A08(pair.first);
                        c54708RJn.mCachedRangeEnd = AbstractC93734aB.A08(pair.second);
                        c54708RJn.mPosition = 0L;
                        c54708RJn.mLength = 0L;
                        c54708RJn.mNewPosition = 0L;
                        c54708RJn.mNewLength = 0L;
                        c54708RJn.mEvictionReason = null;
                        c54708RJn.mTimestamp = System.currentTimeMillis();
                        c54708RJn.mAssetUrl = str4;
                        c54708RJn.mPrefetchTag = str5;
                        c54708RJn.mPrefetchModule = str6;
                        c54708RJn.mIsSecondPhasePrefetch = z;
                        c54708RJn.mContentType = strName2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c7z1.A04.add(c54708RJn);
                        i = -779629743;
                    }
                } else {
                    i = -1095241818;
                }
            } else {
                if (qqe.A00 == 0 && qqe.A01 > 0) {
                    enumC52179Pek = EnumC52179Pek.CACHE_MISS;
                }
                if (this.A03) {
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1427536820);
            throw th;
        }
    }

    @Override // p000X.InterfaceC165517o7
    public void C3Q(String str, String str2, int i, int i2) {
    }

    @Override // p000X.InterfaceC164547mM
    public void CVN(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        int i;
        String str;
        C52537Pp5 c52537Pp5;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        C24750yX.A0I(interfaceC165007nB, c116825eJ);
        C02M.A05("CacheInstrumentationListener.onSpanAdded", 1194047901);
        try {
            if (this.A01 == null || (str = c116825eJ.A06) == null) {
                i = -1774784282;
            } else {
                String strName = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                QNH qnh = this.A00;
                if (qnh != null) {
                    synchronized (qnh) {
                        c52537Pp5 = (C52537Pp5) qnh.A00.get((C116825eJ) qnh.A01.floor(c116825eJ));
                    }
                } else {
                    c52537Pp5 = null;
                }
                String str7 = XplatRemoteAsset.UNKNOWN;
                if (c52537Pp5 != null) {
                    C139526g2 c139526g2 = c52537Pp5.A00;
                    str3 = c139526g2.A04;
                    if (str3 == null) {
                        str3 = "";
                    }
                    str4 = c139526g2.A05;
                    if (str4 == null) {
                        str4 = XplatRemoteAsset.UNKNOWN;
                    }
                    strName = c139526g2.A00.name();
                    str2 = c52537Pp5.A02;
                    if (str2 == null) {
                        str2 = "";
                    }
                    str5 = c52537Pp5.A01;
                    if (str5 == null) {
                        str5 = "";
                    }
                    str6 = c139526g2.A07;
                    if (str6 == null) {
                        str6 = XplatRemoteAsset.UNKNOWN;
                    }
                    String str8 = c139526g2.A06;
                    if (str8 != null) {
                        str7 = str8;
                    }
                    z = c139526g2.A0B;
                } else {
                    str2 = "";
                    str3 = XplatRemoteAsset.UNKNOWN;
                    str4 = str3;
                    str5 = str3;
                    str6 = str3;
                    z = false;
                }
                C7Z1 c7z1 = this.A01;
                if (c7z1 != null) {
                    String str9 = this.A02;
                    if (str9 == null) {
                        str9 = "";
                    }
                    long j = c116825eJ.A04;
                    long j2 = c116825eJ.A03;
                    EnumC52179Pek enumC52179Pek = EnumC52179Pek.SPAN_ADDED;
                    C54708RJn c54708RJn = new C54708RJn();
                    c54708RJn.mOperation = enumC52179Pek;
                    c54708RJn.mCacheName = str9;
                    c54708RJn.mSourceModule = str3;
                    c54708RJn.mSubOrigin = str4;
                    c54708RJn.mRequestType = strName;
                    c54708RJn.mStreamType = str5;
                    c54708RJn.mKey = str;
                    c54708RJn.mPosition = j;
                    c54708RJn.mLength = j2;
                    c54708RJn.mNewPosition = 0L;
                    c54708RJn.mNewLength = 0L;
                    c54708RJn.mEvictionReason = null;
                    c54708RJn.mRequestedRangeStart = 0L;
                    c54708RJn.mRequestedRangeEnd = 0L;
                    c54708RJn.mCachedRangeStart = 0L;
                    c54708RJn.mCachedRangeEnd = 0L;
                    c54708RJn.mContentType = null;
                    c54708RJn.mTimestamp = System.currentTimeMillis();
                    c54708RJn.mAssetUrl = str2;
                    c54708RJn.mPrefetchTag = str6;
                    c54708RJn.mPrefetchModule = str7;
                    c54708RJn.mIsSecondPhasePrefetch = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c7z1.A04.add(c54708RJn);
                }
                i = 441603843;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-515670128);
            throw th;
        }
    }

    @Override // p000X.InterfaceC164547mM
    public void CVO(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C02M.A05(AbstractC93724aA.A00(608), 1076062315);
        C02M.A00(-1775783467);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVP(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2) {
        AbstractC93764aE.A13(interfaceC165007nB, c116825eJ, c116825eJ2);
        CVQ(interfaceC165007nB, c116825eJ, c116825eJ2, C0RG.A0C);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVQ(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2, Integer num) {
        int i;
        C24750yX.A0J(c116825eJ2, num);
        C02M.A05("CacheInstrumentationListener.onSpanTouched", 2125739871);
        try {
            C7Z1 c7z1 = this.A01;
            if (c7z1 == null || c116825eJ == null || num == C0RG.A0N) {
                i = 1811355140;
            } else {
                String str = this.A02;
                if (str == null) {
                    str = "";
                }
                c7z1.A04.add(new C54708RJn(EnumC52179Pek.SPAN_TOUCHED, str, null, null, c116825eJ.A06, null, c116825eJ.A04, c116825eJ.A03, c116825eJ2.A04, c116825eJ2.A03));
                i = 1416607821;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(451306703);
            throw th;
        }
    }

    @Override // p000X.InterfaceC165517o7
    public void CVv(InterfaceC165007nB interfaceC165007nB, String str, long j, long j2) {
    }
}
