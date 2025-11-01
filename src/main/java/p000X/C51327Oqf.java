package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.messaging.inboxfolders.model.FolderEntryPointDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Oqf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51327Oqf extends C4K7 implements InterfaceC55524Rjp {
    public QVf A00;
    public boolean A01;
    public boolean A02;
    public QOJ A03;
    public final AnonymousClass033 A04;
    public final AnonymousClass033 A05;
    public final AnonymousClass033 A06;
    public final C0X0 A07;
    public final Lifecycle A08;
    public final /* synthetic */ MessageRequestsHomeFragment A09;

    public C51327Oqf(MessageRequestsHomeFragment messageRequestsHomeFragment) {
        this.A09 = messageRequestsHomeFragment;
        C0X0 childFragmentManager = messageRequestsHomeFragment.getChildFragmentManager();
        Lifecycle lifecycle = messageRequestsHomeFragment.getLifecycle();
        this.A04 = new AnonymousClass033();
        this.A06 = new AnonymousClass033();
        this.A05 = new AnonymousClass033();
        this.A00 = new QVf();
        this.A02 = false;
        this.A01 = false;
        this.A07 = childFragmentManager;
        this.A08 = lifecycle;
        super.A0D(true);
    }

    private Long A00(int i) {
        Long lValueOf = null;
        int i2 = 0;
        while (true) {
            AnonymousClass033 anonymousClass033 = this.A05;
            if (i2 >= anonymousClass033.A01()) {
                return lValueOf;
            }
            if (AnonymousClass001.A01(anonymousClass033.A05(i2)) == i) {
                if (lValueOf != null) {
                    throw AnonymousClass001.A0P("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(anonymousClass033.A03(i2));
            }
            i2++;
        }
    }

    /* JADX WARN: Finally extract failed */
    private void A01(long j) {
        ViewParent parent;
        AnonymousClass033 anonymousClass033 = this.A04;
        Fragment fragment = (Fragment) anonymousClass033.A06(j);
        if (fragment != null) {
            View view = fragment.mView;
            if (view != null && (parent = view.getParent()) != null) {
                ((ViewGroup) parent).removeAllViews();
            }
            if (!A03(this, j)) {
                this.A06.A0B(j);
            }
            if (!fragment.isAdded()) {
                anonymousClass033.A0B(j);
                return;
            }
            C0X0 c0x0 = this.A07;
            if (c0x0.A1S()) {
                this.A01 = true;
                return;
            }
            if (A03(this, j)) {
                QVf qVf = this.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = qVf.A00.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onFragmentPreSavedInstanceState");
                }
                Fragment.SavedState savedStateA0V = c0x0.A0V(fragment);
                QVf.A00(arrayListA0t);
                this.A06.A0D(j, savedStateA0V);
            }
            QVf qVf2 = this.A00;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it2 = qVf2.A00.iterator();
            if (it2.hasNext()) {
                it2.next();
                throw AnonymousClass001.A0R("onFragmentPreRemoved");
            }
            try {
                C0A7 c0a7 = new C0A7(c0x0);
                c0a7.A0L(fragment);
                c0a7.A08();
                anonymousClass033.A0B(j);
                QVf.A00(arrayListA0t2);
            } catch (Throwable th) {
                QVf.A00(arrayListA0t2);
                throw th;
            }
        }
    }

    public static void A02(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw AnonymousClass001.A0P("Design assumption violated.");
        }
        if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public static boolean A03(C51327Oqf c51327Oqf, long j) {
        return j >= 0 && j < ((long) c51327Oqf.getItemCount());
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0E(C44C c44c) {
        A0K((C51545OvB) c44c);
        A0J();
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0F(C44C c44c) {
        Long lA00 = A00(c44c.A0I.getId());
        if (lA00 != null) {
            long jLongValue = lA00.longValue();
            A01(jLongValue);
            this.A05.A0B(jLongValue);
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ boolean A0G(C44C c44c) {
        return true;
    }

    public void A0J() {
        AnonymousClass033 anonymousClass033;
        Fragment fragment;
        View view;
        if (!this.A01 || this.A07.A1S()) {
            return;
        }
        C0SN c0sn = new C0SN();
        int i = 0;
        while (true) {
            anonymousClass033 = this.A04;
            if (i >= anonymousClass033.A01()) {
                break;
            }
            long jA03 = anonymousClass033.A03(i);
            if (!A03(this, jA03)) {
                c0sn.add(Long.valueOf(jA03));
                this.A05.A0B(jA03);
            }
            i++;
        }
        if (!this.A02) {
            this.A01 = false;
            for (int i2 = 0; i2 < anonymousClass033.A01(); i2++) {
                long jA032 = anonymousClass033.A03(i2);
                if (this.A05.A02(jA032) < 0 && ((fragment = (Fragment) anonymousClass033.A06(jA032)) == null || (view = fragment.mView) == null || view.getParent() == null)) {
                    c0sn.add(Long.valueOf(jA032));
                }
            }
        }
        Iterator it = c0sn.iterator();
        while (it.hasNext()) {
            A01(ECI.A07(it));
        }
    }

    public void A0K(C51545OvB c51545OvB) {
        Fragment fragment = (Fragment) this.A04.A06(c51545OvB.A07);
        if (fragment == null) {
            throw AnonymousClass001.A0P("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) c51545OvB.A0I;
        View view = fragment.mView;
        if (fragment.isAdded()) {
            if (view == null) {
                this.A07.A1I(new C51410Osl(frameLayout, fragment, this), false);
                return;
            }
            if (view.getParent() != null) {
                if (view.getParent() == frameLayout) {
                    return;
                }
            }
            A02(view, frameLayout);
        }
        if (view != null) {
            throw AnonymousClass001.A0P("Design assumption violated.");
        }
        if (!fragment.isAdded()) {
            C0X0 c0x0 = this.A07;
            if (c0x0.A1S()) {
                if (c0x0.A0B) {
                    return;
                }
                this.A08.addObserver(new C54192Qy0(this, c51545OvB, 2));
                return;
            }
            c0x0.A1I(new C51410Osl(frameLayout, fragment, this), false);
            QVf qVf = this.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = qVf.A00.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onFragmentPreAdded");
            }
            try {
                fragment.setMenuVisibility(false);
                C0A7 c0a7 = new C0A7(c0x0);
                c0a7.A0R(fragment, AbstractC10760Rg.A0W("f", c51545OvB.A07));
                c0a7.A0Q(fragment, Lifecycle.State.STARTED);
                c0a7.A08();
                this.A03.A00(false);
                return;
            } finally {
                QVf.A00(arrayListA0t);
            }
        }
        A02(view, frameLayout);
    }

    @Override // p000X.C4K7
    public void Bpl(RecyclerView recyclerView) {
        C06D.A04(AnonymousClass001.A1T(this.A03));
        QOJ qoj = new QOJ(this);
        this.A03 = qoj;
        ViewParent parent = recyclerView.getParent();
        if (!(parent instanceof ViewPager2)) {
            throw C18P.A0d(parent, "Expected ViewPager2 instance. Got: ", AnonymousClass001.A0k());
        }
        ViewPager2 viewPager2 = (ViewPager2) parent;
        qoj.A03 = viewPager2;
        C51562OvU c51562OvU = new C51562OvU(qoj, 0);
        qoj.A02 = c51562OvU;
        viewPager2.A07(c51562OvU);
        C51540Ov4 c51540Ov4 = new C51540Ov4(qoj);
        qoj.A01 = c51540Ov4;
        C51327Oqf c51327Oqf = qoj.A05;
        c51327Oqf.Cm8(c51540Ov4);
        C54191Qxz c54191Qxz = new C54191Qxz(qoj, 4);
        qoj.A00 = c54191Qxz;
        c51327Oqf.A08.addObserver(c54191Qxz);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C51545OvB c51545OvB = (C51545OvB) c44c;
        long j = c51545OvB.A07;
        View view = c51545OvB.A0I;
        int id = view.getId();
        Long lA00 = A00(id);
        if (lA00 != null) {
            long jLongValue = lA00.longValue();
            if (jLongValue != j) {
                A01(jLongValue);
                this.A05.A0B(jLongValue);
            }
        }
        this.A05.A0D(j, Integer.valueOf(id));
        long j2 = i;
        AnonymousClass033 anonymousClass033 = this.A04;
        if (anonymousClass033.A02(j2) < 0) {
            C51325Oqd c51325Oqd = this.A09.A09;
            if (c51325Oqd == null) {
                C24750yX.A0O("tabProvider");
                throw C0RU.createAndThrow();
            }
            EnumC28011By enumC28011By = C51325Oqd.A00(c51325Oqd)[i].A00;
            C27797D4s c27797D4s = new C27797D4s();
            c27797D4s.A02(new FolderNameDrawerFolderKey(EnumC28011By.A0V));
            c27797D4s.A02(new FolderEntryPointDataModel(CKX.A0G));
            ParcelableSecondaryData parcelableSecondaryDataA01 = c27797D4s.A01();
            Integer numA02 = enumC28011By.A02();
            Long lA0b = numA02 != null ? C18O.A0b(numA02) : null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            HashSet hashSetA0e = AbstractC93764aE.A0e("folderName", hashSetA0x, hashSetA0x);
            C24750yX.A0F(lA0b);
            C34491e2 c34491e2A02 = C34491e2.A02(new C70203Jt(enumC28011By, ThreadKey.A09(lA0b.longValue()), parcelableSecondaryDataA01, null, null, hashSetA0e, false, true));
            c34491e2A02.setInitialSavedState((Fragment.SavedState) this.A06.A06(j2));
            anonymousClass033.A0D(j2, c34491e2A02);
        }
        if (view.isAttachedToWindow()) {
            A0K(c51545OvB);
        }
        A0J();
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        List list = C44C.A0J;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        AbstractC22359AkK.A19(frameLayout);
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new C51545OvB(frameLayout);
    }

    @Override // p000X.C4K7
    public void C0G(RecyclerView recyclerView) {
        QOJ qoj = this.A03;
        ViewParent parent = recyclerView.getParent();
        if (!(parent instanceof ViewPager2)) {
            throw C18P.A0d(parent, "Expected ViewPager2 instance. Got: ", AnonymousClass001.A0k());
        }
        ((ViewPager2) parent).A05.A00.remove(qoj.A02);
        C51327Oqf c51327Oqf = qoj.A05;
        c51327Oqf.DGo(qoj.A01);
        c51327Oqf.A08.removeObserver(qoj.A00);
        qoj.A03 = null;
        this.A03 = null;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        C51325Oqd c51325Oqd = this.A09.A09;
        if (c51325Oqd != null) {
            return C51325Oqd.A00(c51325Oqd).length;
        }
        C24750yX.A0O("tabProvider");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        return i;
    }
}
