package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.FbImageView;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class KCQ implements InterfaceC44575Kyv {
    public int A00;
    public Context A01;
    public View A02;
    public PopupMenu A03;
    public C0X0 A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public InterfaceC44613KzX A0E;
    public ThreadKey A0F;
    public ThreadSummary A0G;
    public FbImageView A0H;
    public Executor A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public D5Q A0R;
    public boolean A0S;

    private final void A00(MenuItem menuItem, EnumC34131dQ enumC34131dQ, int i) {
        Drawable drawableA0B;
        if (menuItem != null) {
            menuItem.setTitle(ECG.A0v(this.A01, i));
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A0A);
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
            int iA05 = c45761zkA0D.A05(enumC34131dQ, enumC45771zl);
            Context context = this.A01;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), iA05);
            if (bitmapDecodeResource != null) {
                AbstractC056702i.A00();
                int iA03 = C0CS.A03(C18N.A0F(this.A01), 24.0f);
                Resources resources = context.getResources();
                AbstractC11090Sv.A00(bitmapDecodeResource);
                drawableA0B = new BitmapDrawable(resources, Bitmap.createScaledBitmap(bitmapDecodeResource, iA03, iA03, true));
            } else {
                drawableA0B = AbstractC165617oR.A0D(this.A0A).A0B(enumC34131dQ, enumC45771zl, -16777216);
            }
            menuItem.setIcon(drawableA0B);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, KCQ kcq) {
        C0X0 c0x0 = kcq.A04;
        if (c0x0.A0B) {
            return;
        }
        C42605KDz c42605KDz = new C42605KDz(kcq, 1);
        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(c0x0);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(kcq.A06);
        C24750yX.A0G(migColorSchemeA0o, 0);
        c32799FcAA00.A04 = migColorSchemeA0o;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(fbUserSession, 0);
        if (((C183858kx) C273418w.A0D(kcq.A0C)).A00(fbUserSession, kcq.A0F, kcq.A0G) && C18N.A1X(C273418w.A09(kcq.A0C), 36320811847074682L)) {
            A02(EnumC34131dQ.A5V, AbstractC93744aC.A0k(kcq.A01.getResources(), 2132025392), arrayListA0v, R.id._name_removed__res_0x7f0b073c);
        }
        boolean z = kcq.A0L;
        if (z && kcq.A0M) {
            A02(EnumC34131dQ.A3Y, AbstractC93744aC.A0k(kcq.A01.getResources(), 2132025393), arrayListA0v, R.id._name_removed__res_0x7f0b08f4);
        }
        if (kcq.A0N) {
            A02(EnumC34131dQ.A6l, AbstractC93744aC.A0k(kcq.A01.getResources(), 2132025399), arrayListA0v, R.id._name_removed__res_0x7f0b145f);
        }
        if (z && !kcq.A0F.A15() && !kcq.A0P) {
            A02(EnumC34131dQ.A4U, AbstractC93744aC.A0k(kcq.A01.getResources(), 2132025394), arrayListA0v, R.id._name_removed__res_0x7f0b0a6c);
        }
        if (kcq.A0K && kcq.A0J) {
            A02(EnumC34131dQ.A7I, AbstractC93744aC.A0k(kcq.A01.getResources(), 2132025390), arrayListA0v, R.id._name_removed__res_0x7f0b00b1);
        }
        if (A04(fbUserSession, kcq)) {
            Resources resources = kcq.A01.getResources();
            if (!kcq.A0Q) {
                C273418w.A0G(kcq.A0C);
                int i = C18N.A1X(C1CO.A0A(fbUserSession), 36320811847271291L) ? 2132025391 : 2132025389;
                A02(EnumC34131dQ.A5f, AbstractC93744aC.A0k(resources, i), arrayListA0v, R.id._name_removed__res_0x7f0b00ad);
                ((C22470AmA) C273418w.A0D(kcq.A0D)).A0B(kcq.A0F, "MEDIA_VIEWER_MENU");
            }
        }
        if (kcq.A0O && C18N.A1X(C273418w.A09(kcq.A07), 36322847660002751L)) {
            A02(EnumC34131dQ.A0J, AbstractC93744aC.A0k(kcq.A01.getResources(), 2132025398), arrayListA0v, R.id._name_removed__res_0x7f0b1407);
        }
        c32799FcAA00.A05 = C18N.A0d(arrayListA0v);
        c32799FcAA00.A03 = c42605KDz;
        D5Q d5q = new D5Q(c32799FcAA00);
        kcq.A0R = d5q;
        d5q.A03();
        c0x0.A0s();
        D5Q d5q2 = kcq.A0R;
        if (d5q2 != null) {
            d5q2.A02();
        }
    }

    public static void A02(EnumC34131dQ enumC34131dQ, String str, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(new C28208DQg(enumC34131dQ, str, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(KCQ kcq) {
        if (kcq.A03 == null) {
            View view = kcq.A02;
            PopupMenu popupMenu = new PopupMenu(view.getContext(), view, 8388613, 0, C01942._name_removed__res_0x7f1f0539);
            C273418w.A0G(kcq.A09);
            ThreadKey threadKey = kcq.A0F;
            popupMenu.inflate(R.menu._name_removed__res_0x7f0f0006);
            kcq.A00(popupMenu.getMenu().findItem(R.id._name_removed__res_0x7f0b145f), EnumC34131dQ.A6l, 2132025399);
            kcq.A00(popupMenu.getMenu().findItem(R.id._name_removed__res_0x7f0b08f4), EnumC34131dQ.A3Z, 2132025393);
            kcq.A00(popupMenu.getMenu().findItem(R.id._name_removed__res_0x7f0b073c), EnumC34131dQ.A5V, 2132025392);
            kcq.A00(popupMenu.getMenu().findItem(R.id._name_removed__res_0x7f0b0a6c), EnumC34131dQ.A4U, 2132025394);
            MenuItem menuItemFindItem = popupMenu.getMenu().findItem(R.id._name_removed__res_0x7f0b00b1);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7I;
            kcq.A00(menuItemFindItem, enumC34131dQ, 2132025390);
            if (kcq.A0K) {
                if (kcq.A0J) {
                    if (popupMenu.getMenu().findItem(R.id._name_removed__res_0x7f0b00b1) == null) {
                        popupMenu.getMenu().add(0, R.id._name_removed__res_0x7f0b00b1, popupMenu.getMenu().size(), 2132025390);
                        kcq.A00(popupMenu.getMenu().findItem(R.id._name_removed__res_0x7f0b00b1), enumC34131dQ, 2132025390);
                    }
                }
                if (kcq.A0L || !kcq.A0M) {
                    popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b08f4);
                }
                if (!kcq.A0N) {
                    popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b145f);
                }
                popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b073c);
                if (!threadKey.A15() || kcq.A0P) {
                    popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b0a6c);
                }
                popupMenu.setForceShowIcon(true);
                popupMenu.setOnMenuItemClickListener(new K1V(kcq));
                kcq.A03 = popupMenu;
            }
            popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b073c);
            popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b00b1);
            if (kcq.A0L) {
                popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b08f4);
            }
            if (!kcq.A0N) {
            }
            popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b073c);
            if (!threadKey.A15()) {
                popupMenu.getMenu().removeItem(R.id._name_removed__res_0x7f0b0a6c);
            }
            popupMenu.setForceShowIcon(true);
            popupMenu.setOnMenuItemClickListener(new K1V(kcq));
            kcq.A03 = popupMenu;
        }
    }

    public static final boolean A04(FbUserSession fbUserSession, KCQ kcq) {
        return kcq.A0S && ((C183858kx) C273418w.A0D(kcq.A0C)).A00(fbUserSession, kcq.A0F, kcq.A0G) && !C18N.A1X(C273418w.A09(kcq.A0C), 36320811847074682L);
    }

    @Override // p000X.InterfaceC44575Kyv
    public void BjI() {
        D5Q d5q = this.A0R;
        if (d5q != null) {
            d5q.A01();
        }
        this.A0R = null;
    }

    @Override // p000X.InterfaceC44575Kyv
    public void CEG(Boolean bool, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A0K = z;
        this.A0M = z2;
        this.A0N = z3;
        this.A0J = z4;
        this.A0S = z5;
        if (bool == null) {
            this.A0O = false;
        } else {
            this.A0O = bool.booleanValue();
        }
        this.A02.setVisibility(0);
    }

    @Override // p000X.InterfaceC44575Kyv
    public void CyM(InterfaceC44613KzX interfaceC44613KzX) {
        this.A0E = interfaceC44613KzX;
    }

    @Override // p000X.InterfaceC44575Kyv
    public void DID(int i) {
        this.A0H.setColorFilter(i);
    }

    @Override // p000X.InterfaceC44575Kyv
    public void DJU(ThreadSummary threadSummary) {
        this.A0G = threadSummary;
    }
}
