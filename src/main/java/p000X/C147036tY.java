package p000X;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.ShareScreenEvent;
import com.facebook.xapp.messaging.composer.composermenu.event.ShowComposerMenuEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6tY */
/* loaded from: classes4.dex */
public final class C147036tY implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C2ON A02;
    public final ThreadKey A03;
    public final C27748D2j A04;
    public final InterfaceC144396ol A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    public C147036tY(C147026tX c147026tX) {
        this.A04 = c147026tX.A02;
        this.A03 = c147026tX.A01;
        this.A05 = c147026tX.A03;
        boolean z = c147026tX.A06;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            this.A08 = z;
            this.A02 = c147026tX.A00;
            this.A06 = c147026tX.A04;
            boolean z2 = c147026tX.A05;
            boolValueOf = Boolean.valueOf(z2);
            if (boolValueOf != null) {
                this.A07 = z2;
                this.A00 = null;
                return;
            }
        }
        Preconditions.checkNotNull(boolValueOf);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(ShowComposerMenuEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ComposerMenuPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c6  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        Integer numValueOf;
        Iterable iterableA1E;
        int i;
        C74E c74eBJJ;
        C152787Cp c152787Cp;
        if (composerEvent instanceof ShowComposerMenuEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            ShowComposerMenuEvent showComposerMenuEvent = (ShowComposerMenuEvent) composerEvent;
            C27748D2j c27748D2j = this.A04;
            boolean z = this.A07;
            ThreadKey threadKey = this.A03;
            C2ON c2on = this.A02;
            boolean z2 = this.A08;
            InterfaceC144396ol interfaceC144396ol = this.A05;
            String strA03 = this.A06;
            C1508870h c1508870h = (C1508870h) InterfaceC1518978u.A00(interfaceC1518978u, C1508870h.class);
            C147186tn c147186tn = (C147186tn) InterfaceC1518978u.A00(interfaceC1518978u, C147186tn.class);
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0J(showComposerMenuEvent, capabilities);
            C24750yX.A0G(c1508870h, 11);
            C24750yX.A0G(c147186tn, 12);
            C271918d c271918dA00 = C271918d.A00(68503);
            View viewA04 = showComposerMenuEvent.A00.A04(showComposerMenuEvent.A01);
            if (viewA04 != null) {
                Context context = c137236bs.A00;
                MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
                C181738gw c181738gw = (C181738gw) c271918dA00.get();
                C24750yX.A0G(migColorScheme, 0);
                c181738gw.A00 = migColorScheme;
                MigColorScheme migColorScheme2 = ((C181738gw) c271918dA00.get()).A00;
                if (migColorScheme2 == null || (numValueOf = Integer.valueOf(migColorScheme2.B7S())) == null) {
                    return;
                }
                int iIntValue = numValueOf.intValue();
                int i2 = c147186tn.A00;
                ImmutableList immutableList = c1508870h.A00;
                C24750yX.A0C(immutableList);
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    C70T c70t = (C70T) it.next();
                    arrayListA1R.add(new C27318CsY(context.getDrawable(c70t.A02), new DX4(c137236bs, c70t), C18N.A0t(context, c70t.A00), i2, iIntValue));
                }
                if (c27748D2j != null) {
                    C4s c4s = c27748D2j.A00;
                    C72O c72oA00 = C4s.A00(c4s);
                    C27318CsY c27318CsYA00 = c72oA00 != null ? C27748D2j.A00(c4s, EnumC78663l7.A0K, c72oA00, c137236bs, 2132025675) : null;
                    C72O c72oA02 = C4s.A02(c4s, interfaceC1518978u);
                    C27318CsY c27318CsYA002 = c72oA02 != null ? C27748D2j.A00(c4s, EnumC78663l7.A0z, c72oA02, c137236bs, 2132025679) : null;
                    C72O c72oA01 = C4s.A01(c4s, capabilities, interfaceC1518978u);
                    iterableA1E = AbstractC93734aB.A1E(new C27318CsY[]{c27318CsYA00, c27318CsYA002, c72oA01 != null ? C27748D2j.A00(c4s, EnumC78663l7.A0p, c72oA01, c137236bs, 2132025680) : null, C4s.A0A(c4s) ? C27748D2j.A00(c4s, EnumC78663l7.A0h, AbstractC26580Cg5.A00(new C2ZU(EnumC34131dQ.A4Q)), c137236bs, 2132025678) : null, ((C40501pk) C273418w.A0D(((AbstractC22421AlL) c4s).A07)).A09(c4s.A04) ? C27748D2j.A00(c4s, EnumC78663l7.A1E, new C72O(null, ShareScreenEvent.A00, null, null, new C2ZU(EnumC34131dQ.A6a), 2132033001, -1, true), c137236bs, 2132025681) : null});
                    if (iterableA1E == null) {
                        iterableA1E = C17700kr.A00;
                    }
                }
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(iterableA1E, arrayListA1R);
                if (arrayListA0e.isEmpty()) {
                    return;
                }
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
                if (c62112rgA0A.isSampled()) {
                    if (threadKey != null) {
                        c152787Cp = new C152787Cp();
                        AbstractC93764aE.A0r(c152787Cp, threadKey);
                    } else {
                        c152787Cp = null;
                    }
                    AbstractC93754aD.A18(C72M.A0A, c152787Cp, c62112rgA0A);
                    c62112rgA0A.Beo();
                }
                ((C181738gw) c271918dA00.get()).A00(context, viewA04, new PopupWindow.OnDismissListener() { // from class: X.7bT
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                    }
                }, fbUserSessionA0M, null, arrayListA0e, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009d), z);
                C2J8 c2j8 = (C2J8) AbstractC272018e.A05(69308);
                int i3 = !z2 ? 1 : 0;
                if (interfaceC144396ol == null || (c74eBJJ = interfaceC144396ol.BJJ()) == null) {
                    i = 24;
                } else {
                    i = 36;
                    if (!c74eBJJ.A02()) {
                    }
                }
                C80113nm c80113nmA00 = AbstractC79973nY.A00();
                String str = c80113nmA00 != null ? c80113nmA00.A04 : null;
                C24750yX.A0G(fbUserSessionA0M, 0);
                String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
                if (strA03 == null) {
                    strA03 = C24750yX.A03(c2j8.A00.A01);
                }
                C23261Azt c23261Azt = new C23261Azt();
                c23261Azt.A07("local_call_id", str);
                C2J8.A0D(c2on, c23261Azt, c2j8, "plus_icon", strA0g, strA03, i, i3);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
