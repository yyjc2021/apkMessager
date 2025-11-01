package p000X;

import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class ELL {
    public C7XR A00;
    public String A01;
    public boolean A02;
    public final C273418w A03 = AbstractC93734aB.A0X();

    public static int A00(Number number) {
        int iIntValue = number.intValue();
        if (iIntValue == 0) {
            return 1;
        }
        int i = 2;
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return 3;
            }
            i = 4;
            if (iIntValue != 3) {
                return 5;
            }
        }
        return i;
    }

    public final synchronized void A01() {
        FriendsTabFragment friendsTabFragment;
        C32789Fbq c32789Fbq;
        C7XR c7xr = this.A00;
        if (c7xr != null && (c32789Fbq = (friendsTabFragment = c7xr.A00).A0U) != null) {
            Preconditions.checkNotNull(friendsTabFragment.A03);
            c32789Fbq.A02.A05(Long.valueOf(c32789Fbq.A01.now()));
            friendsTabFragment.A0U.A04.A02();
            ((ELN) friendsTabFragment.A0o.get()).A00 = null;
        }
        this.A01 = null;
    }

    public final void A02(FL5 fl5, int i, long j) {
        if (this.A01 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "content_discovery_long_press");
            if (c62112rgA0A.isSampled()) {
                String str = this.A01;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC93734aB.A1L(c62112rgA0A, str);
                C62112rg.A07(c62112rgA0A, "ui_section", ECH.A00(this.A02 ? 1 : 0));
                ECK.A1R(c62112rgA0A, j);
                C62112rg.A07(c62112rgA0A, "surface", AbstractC34275GFy.A01(fl5));
                C62112rg.A07(c62112rgA0A, TraceFieldType.ContentType, AbstractC34275GFy.A00(i));
                c62112rgA0A.Beo();
            }
        }
    }

    public final void A03(FL5 fl5, Integer num, String str, String str2, String str3, int i, int i2) {
        if (this.A01 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "content_discovery_conversion");
            if (c62112rgA0A.isSampled()) {
                String str4 = this.A01;
                if (str4 == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC93734aB.A1L(c62112rgA0A, str4);
                C62112rg.A07(c62112rgA0A, "ui_section", ECH.A00(this.A02 ? 1 : 0));
                ECK.A1R(c62112rgA0A, i);
                C62112rg.A07(c62112rgA0A, "surface", AbstractC34275GFy.A01(fl5));
                C62112rg.A07(c62112rgA0A, TraceFieldType.ContentType, AbstractC34275GFy.A00(i2));
                C62112rg.A07(c62112rgA0A, "actions", A00(num));
                c62112rgA0A.A7f("content_id", str);
                c62112rgA0A.A7f("content_owner_id", str2);
                c62112rgA0A.A7f("ranking_request_id", str3);
                c62112rgA0A.Beo();
            }
        }
    }

    public final void A04(FL5 fl5, Integer num, String str, String str2, String str3, int i, int i2) {
        AbstractC22361AkM.A0y(3, num, str, str2);
        if (this.A01 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "content_discovery_result_selected");
            if (c62112rgA0A.isSampled()) {
                String str4 = this.A01;
                if (str4 == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC93734aB.A1L(c62112rgA0A, str4);
                C62112rg.A07(c62112rgA0A, "ui_section", ECH.A00(this.A02 ? 1 : 0));
                ECK.A1R(c62112rgA0A, i);
                C62112rg.A07(c62112rgA0A, "surface", AbstractC34275GFy.A01(fl5));
                C62112rg.A07(c62112rgA0A, TraceFieldType.ContentType, AbstractC34275GFy.A00(i2));
                C62112rg.A07(c62112rgA0A, "actions", A00(num));
                c62112rgA0A.A7f("content_id", str);
                c62112rgA0A.A7f("content_owner_id", str2);
                c62112rgA0A.A7f("ranking_request_id", str3);
                c62112rgA0A.Beo();
            }
        }
    }

    public final synchronized void A05(Integer num) {
        C24750yX.A0G(num, 0);
        if (this.A01 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "content_discovery_end");
            if (c62112rgA0A.isSampled()) {
                String str = this.A01;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC93734aB.A1L(c62112rgA0A, str);
                c62112rgA0A.A0H("entry_point");
                int iIntValue = num.intValue();
                int i = 1;
                if (iIntValue != 0) {
                    i = 2;
                    if (iIntValue != 1) {
                        i = 3;
                        if (iIntValue != 2) {
                            i = 4;
                        }
                    }
                }
                C62112rg.A07(c62112rgA0A, "end_actions", i);
                if (this.A02) {
                    C62112rg.A07(c62112rgA0A, "surface", AbstractC34275GFy.A01(FL5.A08));
                }
                c62112rgA0A.Beo();
            }
            A01();
        }
    }
}
