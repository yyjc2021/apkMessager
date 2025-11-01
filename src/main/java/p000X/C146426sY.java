package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.sticker.favorite.impl.MsysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2;
import java.util.EnumMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.6sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146426sY {
    public InterfaceC164747mh A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C31749Erp A0D;
    public final C31749Erp A0E;
    public final boolean A0F;
    public final Context A0G;
    public final EBH A0H;
    public final InterfaceC163967lM A0I;

    public C146426sY(Context context, FbUserSession fbUserSession, EBH ebh, InterfaceC163967lM interfaceC163967lM, boolean z) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A0G = context;
        this.A01 = fbUserSession;
        this.A0F = z;
        this.A0H = ebh;
        this.A0I = interfaceC163967lM;
        this.A04 = C273318u.A00(67617);
        this.A08 = C273318u.A01(context, 67008);
        this.A06 = C273318u.A00(67009);
        this.A05 = C273318u.A00(115552);
        this.A0B = C273318u.A00(101277);
        this.A0A = C273318u.A00(101276);
        this.A07 = C273518x.A00(68452);
        this.A09 = C273318u.A01(context, 49533);
        this.A02 = C273318u.A00(68971);
        this.A0C = C273318u.A00(49501);
        this.A03 = C273318u.A00(101274);
        this.A0E = new C31749Erp(new C146446sa(), EnumC146436sZ.A0A, 2132033456);
        this.A0D = new C31749Erp(new C146456sb(fbUserSession, ebh), EnumC146436sZ.A07, 2132033454);
    }

    public static final C31749Erp A00(FbUserSession fbUserSession, C146426sY c146426sY, CKJ ckj) {
        EnumC146436sZ enumC146436sZ = EnumC146436sZ.A06;
        N1d n1d = (N1d) C273418w.A0D(c146426sY.A06);
        C41710JmF c41710JmF = (C41710JmF) C273418w.A0D(c146426sY.A05);
        EBH ebh = c146426sY.A0H;
        boolean z = c146426sY.A0F;
        C24750yX.A0J(n1d, c41710JmF);
        C159517dt c159517dt = new C159517dt();
        c159517dt.A00 = fbUserSession;
        c159517dt.A03 = n1d;
        c159517dt.A01 = c41710JmF;
        c159517dt.A02 = ebh;
        c159517dt.A04 = ckj;
        c159517dt.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C31749Erp(c159517dt, enumC146436sZ, 2132033453);
    }

    public static final C31749Erp A01(FbUserSession fbUserSession, C146426sY c146426sY, CKJ ckj) {
        EnumC146436sZ enumC146436sZ = EnumC146436sZ.A08;
        N1d n1d = (N1d) C273418w.A0D(c146426sY.A06);
        C41710JmF c41710JmF = (C41710JmF) C273418w.A0D(c146426sY.A05);
        EBH ebh = c146426sY.A0H;
        C24750yX.A0J(n1d, c41710JmF);
        C159507ds c159507ds = new C159507ds();
        c159507ds.A00 = fbUserSession;
        c159507ds.A03 = n1d;
        c159507ds.A01 = c41710JmF;
        c159507ds.A02 = ebh;
        c159507ds.A04 = ckj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C31749Erp(c159507ds, enumC146436sZ, 2132033455);
    }

    public void A02(Context context, View view, Fragment fragment, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS, CKJ ckj) {
        List listA0B;
        AbstractC93764aE.A0k(0, context, interfaceC22548AnS, ckj);
        if (fragment == null) {
            fragment = (c0x0 == null || (listA0B = c0x0.A0U.A0B()) == null) ? null : (Fragment) AbstractC12100Xa.A0a(listA0B, 0);
        }
        if (ckj == CKJ.A04 || fragment == null) {
            return;
        }
        InterfaceC163967lM c146266sH = this.A0I;
        if (c146266sH == null) {
            C273418w.A0G(this.A03);
            c146266sH = new C146266sH(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009c));
        }
        InterfaceC164747mh interfaceC164747mhB74 = c146266sH.B74(sticker, AbstractC93744aC.A1X(ckj, CKJ.A07));
        this.A00 = interfaceC164747mhB74;
        interfaceC164747mhB74.D6s();
        interfaceC164747mhB74.CyT();
        interfaceC164747mhB74.Cwa(interfaceC22548AnS.CsH(C0RG.A0u));
        InterfaceC164747mh interfaceC164747mh = this.A00;
        if (interfaceC164747mh != null) {
            interfaceC164747mh.D6q();
            interfaceC164747mh.ARo(context, this.A01, sticker);
        }
        View rootView = view.getRootView();
        ColorDrawable colorDrawable = new ColorDrawable(interfaceC22548AnS.CsH(C0RG.A0A));
        colorDrawable.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
        rootView.getOverlay().add(colorDrawable);
        fragment.getLifecycle().addObserver(new C34552GbP(rootView, this));
    }

    public void A03(Context context, View view, Fragment fragment, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS, CKJ ckj, EnumMap enumMap, Function0 function0) {
        Boolean boolA0g;
        List listA0B;
        Object objPrevious;
        C0X0 childFragmentManager = c0x0;
        Fragment fragment2 = fragment;
        AbstractC93754aD.A1K(context, interfaceC22548AnS);
        AbstractC93754aD.A1M(sticker, ckj);
        if (fragment == null) {
            if (c0x0 == null || (listA0B = childFragmentManager.A0U.A0B()) == null) {
                return;
            }
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0B);
            while (true) {
                if (!listIteratorA0z.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIteratorA0z.previous();
                    if (((Fragment) objPrevious).mView != null) {
                        break;
                    }
                }
            }
            fragment2 = (Fragment) objPrevious;
            if (fragment2 == null) {
                return;
            }
        } else if (c0x0 == null && (childFragmentManager = fragment2.getChildFragmentManager()) == null) {
            return;
        }
        C1518378o c1518378o = new C1518378o();
        c1518378o.A00 = AbstractC188278uD.A00(sticker.A0F) ? 2132023126 : 2132021510;
        try {
            boolA0g = Boolean.valueOf(((C142776m2) C273418w.A0D(this.A09)).A00(this.A01).A00.contains(sticker));
        } catch (Exception e) {
            C18960nH.A05(C142776m2.class, "could not fetch recent stickers", e);
            boolA0g = C18N.A0g();
        }
        boolean zBooleanValue = boolA0g.booleanValue();
        String str = sticker.A0D;
        if (str != null) {
            C169467w0 c169467w0 = (C169467w0) C273418w.A0D(this.A08);
            boolean zA00 = AbstractC184588mE.A00(sticker);
            boolean z = this.A0F;
            C35890H6c c35890H6c = new C35890H6c(context, view, fragment2, childFragmentManager, c1518378o, this, sticker, interfaceC22548AnS, ckj, enumMap, function0, zBooleanValue);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(c169467w0.A06);
            C169467w0.A00(c169467w0);
            if (zA00 || AbstractC18180ln.A0g(str) == null) {
                InterfaceC76673fl interfaceC76673fl = c169467w0.A04.A00.A00;
                c169467w0.A01 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new MsysFavoriteStickerFetcher$isFavoriteStickerAndExistsOnDb$2((C46259LvB) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA04, 66925), (C37781kC) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA04, 65700), c35890H6c, c169467w0, str, null, z), AbstractC43061un.A00(fragment2, AbstractC43031uk.A01()), 2);
            } else {
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A05(c169467w0.A04.A00.A00, fbUserSessionA04, 66925);
                long j = Long.parseLong(str);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LA5(3, j, mailboxFeature, mailboxFutureImplA04), false);
                c169467w0.A00 = (C4AO) mailboxFutureImplA04.addResultCallback(C273418w.A0E(c169467w0.A05), new C22414AlE(c35890H6c, c169467w0, 11));
            }
        }
    }
}
