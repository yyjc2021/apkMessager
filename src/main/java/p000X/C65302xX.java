package p000X;

import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.2xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65302xX implements C4A8 {
    public WeakReference A00;

    @Override // p000X.C4A8
    public void Bhh(List list) {
        C02M.A05("HomeDrawerImpressionTracker.logViewImpression", 2109458445);
        try {
            C4A8 c4a8 = (C4A8) this.A00.get();
            if (c4a8 != null) {
                c4a8.Bhh(list);
            }
            C02M.A00(1988047228);
        } catch (Throwable th) {
            C02M.A00(-14016562);
            throw th;
        }
    }

    @Override // p000X.C4A8
    public void Bm2(C51802Rf c51802Rf) {
        C02M.A05("HomeDrawerImpressionTracker.notifyItemInViewport", -127071772);
        try {
            C4A8 c4a8 = (C4A8) this.A00.get();
            if (c4a8 != null) {
                c4a8.Bm2(c51802Rf);
            }
            C02M.A00(-117283265);
        } catch (Throwable th) {
            C02M.A00(-1789707583);
            throw th;
        }
    }

    @Override // p000X.C4A8
    public void Bm4(C51802Rf c51802Rf) {
        C02M.A05("HomeDrawerImpressionTracker.notifyItemNotInViewport", -1917293422);
        try {
            C4A8 c4a8 = (C4A8) this.A00.get();
            if (c4a8 != null) {
                c4a8.Bm4(c51802Rf);
            }
            C02M.A00(-2090005817);
        } catch (Throwable th) {
            C02M.A00(1788629034);
            throw th;
        }
    }

    @Override // p000X.C4A8
    public void D0Q(boolean z) {
        C02M.A05("HomeDrawerImpressionTracker.setIsVisibleToUser", -345028076);
        try {
            C4A8 c4a8 = (C4A8) this.A00.get();
            if (c4a8 != null) {
                c4a8.D0Q(z);
            }
            C02M.A00(90073899);
        } catch (Throwable th) {
            C02M.A00(-520533903);
            throw th;
        }
    }

    @Override // p000X.C4A8
    public void DII(AnonymousClass033 anonymousClass033, boolean z) {
        C24750yX.A0G(anonymousClass033, 0);
        C02M.A05("HomeDrawerImpressionTracker.updateItemsForPageVisibility", 981866144);
        try {
            C4A8 c4a8 = (C4A8) this.A00.get();
            if (c4a8 != null) {
                c4a8.DII(anonymousClass033, z);
            }
            C02M.A00(1259867909);
        } catch (Throwable th) {
            C02M.A00(1918117787);
            throw th;
        }
    }
}
