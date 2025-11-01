package p000X;

import java.util.ArrayList;
import java.util.Locale;

/* renamed from: X.1aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC32831aq implements Runnable {
    public static final String __redex_internal_original_name = "FbtLoggerImpl$logStringImpression$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1G1 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ int[] A04;

    public RunnableC32831aq(C1G1 c1g1, String str, String str2, int[] iArr, int i) {
        this.A01 = c1g1;
        this.A00 = i;
        this.A04 = iArr;
        this.A02 = str;
        this.A03 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        C1G1 c1g1 = this.A01;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c1g1.A03.get()), C1OD.A02, "intl_android_string_impressions");
        if (c62112rgA00.isSampled()) {
            C1D3 c1d3 = c1g1.A01;
            Locale localeA04 = c1d3.A04();
            Locale localeA03 = c1d3.A03();
            int i2 = this.A00;
            int[] iArr = this.A04;
            int length = iArr.length;
            ArrayList arrayList = new ArrayList(length + 2);
            arrayList.add(0L);
            if (i2 != 0) {
                arrayList.add(Long.valueOf(i2 != 1 ? i2 != 2 ? i2 : 2L : 1L));
            } else {
                arrayList.add(0L);
            }
            for (int i3 = 0; i3 < length; i3 += 2) {
                int i4 = iArr[i3];
                C18N.A1R(arrayList, i4);
                int i5 = iArr[i3 + 1];
                if (i4 == 0) {
                    i = 2;
                    if (i5 != 1) {
                        if (i5 != 2) {
                        }
                    }
                    i5 = i;
                } else if (i4 == 1) {
                    int iB2m = AbstractC55232dU.A00(C24750yX.A03(localeA04)).B2m(i5);
                    if (iB2m != 0) {
                        i = 2;
                        if (iB2m != 1) {
                            i = 3;
                            if (iB2m != 2) {
                                i = 4;
                                if (iB2m != 3) {
                                    i = 5;
                                    if (iB2m != 4) {
                                        i = 6;
                                    }
                                }
                            }
                        } else if (i5 == 1) {
                            i = 1;
                        }
                    } else {
                        i = 0;
                    }
                    i5 = i;
                }
                C18N.A1R(arrayList, i5);
            }
            c62112rgA00.A7f("app_locale", localeA04.toString());
            c62112rgA00.A7f("client_string_id", this.A02);
            c62112rgA00.A7f("device_locale", Locale.getDefault().toString());
            c62112rgA00.A7f("requested_locale", localeA03.toString());
            c62112rgA00.A7f("requested_fb_locale", AbstractC33061bF.A02(localeA03));
            c62112rgA00.A7f("translation_bundle_type", this.A03);
            c62112rgA00.A6X("logger_version", 0L);
            c62112rgA00.A7f("logger_name", "FbtLoggerImpl");
            c62112rgA00.A7u("requested_variations", arrayList);
            Object obj = c1g1.A02.A00.get();
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            c62112rgA00.A5N("are_downloadable_strings_disabled", (Boolean) obj);
            c62112rgA00.Beo();
        }
    }
}
