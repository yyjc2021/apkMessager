package p000X;

import android.graphics.Color;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class K5F implements InterfaceC76533fV {
    public static final C28R A05 = new C28R("QPL", "QPL Events", -1);
    public final C0M4 A00 = C271818c.A00(115359);
    public final C0M4 A01 = AbstractC36436HSr.A0X();
    public volatile Integer A02 = C0RG.A00;
    public volatile Pattern A03;
    public volatile boolean A04;

    private void A00(InterfaceC09780Mr interfaceC09780Mr, String str, String str2, long j) {
        Object[] objArr;
        String str3;
        if (AbstractC40380JBx.A00(this.A03, interfaceC09780Mr.getMarkerId())) {
            String str4 = str2;
            if (str2 == null) {
                str4 = "";
            }
            if (this.A02 != C0RG.A00) {
                if (this.A02 != C0RG.A01) {
                    return;
                }
                Locale locale = Locale.US;
                if (!str.toLowerCase(locale).contains("cancel")) {
                    String lowerCase = str4.toLowerCase(locale);
                    if (!lowerCase.contains("fail") && !lowerCase.contains("cancel")) {
                        return;
                    }
                }
            }
            String strA00 = AbstractC105524xO.A00(interfaceC09780Mr.getMarkerId());
            C37851Hyq c37851Hyq = (C37851Hyq) this.A00.get();
            C28R c28r = A05;
            Locale locale2 = Locale.US;
            if (str2 != null) {
                objArr = new Object[]{str, strA00, str2};
                str3 = "%s %s %s";
            } else {
                objArr = new Object[]{str, strA00};
                str3 = "%s %s";
            }
            c37851Hyq.A06(c28r, String.format(locale2, str3, objArr), j);
        }
    }

    @Override // p000X.InterfaceC76533fV
    public void CDk(InterfaceC09780Mr interfaceC09780Mr) {
    }

    @Override // p000X.InterfaceC76533fV
    public void CDm(C06S c06s, InterfaceC09780Mr interfaceC09780Mr, String str, long j) {
        AbstractC93764aE.A0i();
        A00(interfaceC09780Mr, "Point", AbstractC10760Rg.A0Z(str, c06s == null ? "" : AnonymousClass001.A0Z(c06s, " ", AnonymousClass001.A0k())), j);
    }

    @Override // p000X.InterfaceC76533fV
    public void D0b(Integer num) {
        if (this.A02 != num) {
            this.A02 = num;
            if (this.A04) {
                Integer num2 = this.A02;
                Integer num3 = C0RG.A00;
                C0M4 c0m4 = this.A00;
                C37851Hyq c37851Hyq = (C37851Hyq) c0m4.get();
                if (num2 != num3) {
                    int iArgb = Color.argb(128, 255, 0, 0);
                    WeakReference weakReference = c37851Hyq.A01;
                    if (weakReference != null && weakReference.get() != null) {
                        AbstractC165617oR.A11(AbstractC36435HSq.A0h(weakReference), iArgb);
                    }
                    ((C37851Hyq) c0m4.get()).A07(false);
                    return;
                }
                int iArgb2 = Color.argb(128, 0, 0, 0);
                WeakReference weakReference2 = c37851Hyq.A01;
                if (weakReference2 != null && weakReference2.get() != null) {
                    AbstractC165617oR.A11(AbstractC36435HSq.A0h(weakReference2), iArgb2);
                }
                ((C37851Hyq) c0m4.get()).A07(true);
            }
        }
    }

    @Override // p000X.InterfaceC76533fV
    public void D2c(Pattern pattern) {
        this.A03 = pattern;
    }

    @Override // p000X.InterfaceC76533fV
    public /* synthetic */ void DHd(int i) {
    }

    @Override // p000X.InterfaceC76533fV
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
        AbstractC93764aE.A0i();
        long jB10 = interfaceC09780Mr.B10() + interfaceC09780Mr.Akm();
        short sAvJ = interfaceC09780Mr.AvJ();
        A00(interfaceC09780Mr, "Cancel", AbstractC10760Rg.A0k(sAvJ != 0 ? AbstractC065906w.A00(sAvJ) : null, " ", String.format(Locale.US, "%dms", AnonymousClass001.A1Z(interfaceC09780Mr.Akm()))), jB10);
    }

    @Override // p000X.InterfaceC76533fV
    public void onMarkerRestart(InterfaceC09780Mr interfaceC09780Mr) {
        AbstractC93764aE.A0i();
        A00(interfaceC09780Mr, "Restart", null, -1L);
    }

    @Override // p000X.InterfaceC76533fV
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        if (this.A04 && this.A02 == C0RG.A00) {
            ((C37851Hyq) this.A00.get()).A07(true);
        }
        AbstractC93764aE.A0i();
        A00(interfaceC09780Mr, "Start", null, interfaceC09780Mr.B10());
    }

    @Override // p000X.InterfaceC76533fV
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        AbstractC93764aE.A0i();
        long jB10 = interfaceC09780Mr.B10() + interfaceC09780Mr.Akm();
        short sAvJ = interfaceC09780Mr.AvJ();
        A00(interfaceC09780Mr, "Stop ", AbstractC10760Rg.A0k(sAvJ != 0 ? AbstractC065906w.A00(sAvJ) : null, " ", String.format(Locale.US, "%dms", AnonymousClass001.A1Z(interfaceC09780Mr.Akm()))), jB10);
    }

    @Override // p000X.InterfaceC76533fV
    public void setEnabled(boolean z) {
        if (this.A04 != z) {
            this.A04 = z;
            C18N.A0V(this.A01).updateListenerMarkers();
            ((C37851Hyq) this.A00.get()).A07(z);
        }
    }
}
