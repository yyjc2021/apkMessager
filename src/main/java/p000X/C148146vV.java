package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ExpressionClickedEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6vV */
/* loaded from: classes4.dex */
public final class C148146vV implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C146906tL A02;
    public final InterfaceC30110E8w A03;
    public final ImmutableList A04;

    public C148146vV(C148106vL c148106vL) {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = immutableListM410of;
        this.A02 = c146906tL;
        InterfaceC30110E8w interfaceC30110E8w = c148106vL.A00;
        if (interfaceC30110E8w == null) {
            Preconditions.checkNotNull(interfaceC30110E8w);
            throw C0RU.createAndThrow();
        }
        this.A03 = interfaceC30110E8w;
        this.A04 = c148106vL.A01;
        this.A00 = null;
    }

    public static final ImmutableList A00(Capabilities capabilities, ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (capabilities.A00(((AnonymousClass700) next).A02)) {
                builder.add(next);
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    private void A01(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
        if (this.A01) {
            return;
        }
        AnonymousClass704 anonymousClass704 = (AnonymousClass704) interfaceC1518978u.AW9(AnonymousClass704.class);
        C146906tL c146906tL = this.A02;
        C24750yX.A0G(capabilities, 1);
        C24750yX.A0G(anonymousClass704, 2);
        C24750yX.A0G(c146906tL, 3);
        ImmutableList immutableList = anonymousClass704.A01;
        C24750yX.A0C(immutableList);
        c146906tL.A00 = immutableList;
        boolean z = anonymousClass704.A02;
        interfaceC1518978u.Cvj(new AnonymousClass704(A00(capabilities, immutableList), anonymousClass704.A00, z));
        this.A01 = true;
    }

    public static final void A02(C70I c70i, InterfaceC1518978u interfaceC1518978u, C70D c70d, C70E c70e, InterfaceC30110E8w interfaceC30110E8w, AnonymousClass704 anonymousClass704, C70H c70h, C1509770r c1509770r) {
        C24750yX.A0G(anonymousClass704, 1);
        C24750yX.A0G(interfaceC30110E8w, 7);
        boolean z = true;
        if ((c70e == null || !c70e.A00 || !c70e.A01) && ((c70h == null || !c70h.A05 || !c70h.A07) && ((c70i == null || !c70i.A00 || !c70i.A01) && ((c70d == null || !c70d.A03 || !c70d.A05) && (c1509770r == null || !c1509770r.A01 || !c1509770r.A02))))) {
            z = false;
        }
        if (!anonymousClass704.A02 || z) {
            return;
        }
        interfaceC1518978u.Cvj(new AnonymousClass704(anonymousClass704.A01, interfaceC30110E8w.AjJ(interfaceC1518978u), false));
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, ActivateEvent.class, ExpressionClickedEvent.class, ActivateRowSelectorPluginEvent.class, BackPressEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "RowSelectorPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00fc  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        ComposerEvent composerEvent2;
        ComposerEvent composerEvent3;
        if ((composerEvent instanceof DataSourceComposerEvent) && (((DataSourceComposerEvent) composerEvent).A00 instanceof Capabilities)) {
            A01(capabilities, interfaceC1518978u);
            AnonymousClass704 anonymousClass704 = (AnonymousClass704) interfaceC1518978u.AW9(AnonymousClass704.class);
            InterfaceC30110E8w interfaceC30110E8w = this.A03;
            ImmutableList immutableList = (ImmutableList) this.A02.A00;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(capabilities, 2);
            C24750yX.A0G(anonymousClass704, 3);
            C24750yX.A0G(interfaceC30110E8w, 4);
            C24750yX.A0G(immutableList, 5);
            ImmutableList immutableList2 = anonymousClass704.A01;
            C24750yX.A0C(immutableList2);
            ImmutableList immutableListA00 = A00(capabilities, immutableList);
            if (C24750yX.areEqual(immutableListA00, immutableList2)) {
                return;
            }
            boolean z = anonymousClass704.A02;
            int i = anonymousClass704.A00;
            interfaceC1518978u.Cvj(new AnonymousClass704(immutableListA00, i, z));
            if (z) {
                if (immutableListA00.isEmpty()) {
                    composerEvent3 = ActivateRowSelectorPluginEvent.A03;
                } else {
                    Object objA0a = AbstractC12100Xa.A0a(immutableList2, i);
                    int iIndexOf = immutableList2.indexOf(objA0a);
                    int iIndexOf2 = immutableListA00.indexOf(objA0a);
                    if (iIndexOf2 != -1) {
                        if (iIndexOf != iIndexOf2) {
                            interfaceC1518978u.Cvj(new AnonymousClass704(immutableListA00, iIndexOf2, z));
                            return;
                        }
                        return;
                    } else {
                        AnonymousClass700 anonymousClass700 = (AnonymousClass700) AbstractC12100Xa.A0a(immutableList2, interfaceC30110E8w.AjJ(interfaceC1518978u));
                        if (anonymousClass700 == null) {
                            Object objA0U = AbstractC12100Xa.A0U(immutableListA00);
                            C24750yX.A0C(objA0U);
                            anonymousClass700 = (AnonymousClass700) objA0U;
                        }
                        C24750yX.A0G(anonymousClass700, 1);
                        composerEvent3 = anonymousClass700.A03;
                    }
                }
                AbstractC167517se.A02(c137236bs, composerEvent3);
                return;
            }
            return;
        }
        if (composerEvent instanceof ActivateRowSelectorPluginEvent) {
            A01(capabilities, interfaceC1518978u);
            AnonymousClass704 anonymousClass7042 = (AnonymousClass704) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass704.class);
            C70H c70h = (C70H) interfaceC1518978u.AWb(C70H.class);
            C70I c70i = (C70I) interfaceC1518978u.AWb(C70I.class);
            C70E c70e = (C70E) interfaceC1518978u.AWb(C70E.class);
            C1509770r c1509770r = (C1509770r) interfaceC1518978u.AWb(C1509770r.class);
            C70D c70d = (C70D) interfaceC1518978u.AWb(C70D.class);
            InterfaceC30110E8w interfaceC30110E8w2 = this.A03;
            AbstractC93754aD.A1K(c137236bs, anonymousClass7042);
            C24750yX.A0G(interfaceC30110E8w2, 8);
            if (!anonymousClass7042.A02) {
                ImmutableList immutableList3 = anonymousClass7042.A01;
                if (immutableList3.isEmpty()) {
                    A02(c70i, interfaceC1518978u, c70d, c70e, interfaceC30110E8w2, anonymousClass7042, c70h, c1509770r);
                    AbstractC167517se.A02(c137236bs, ActivateText.A04);
                    composerEvent2 = FocusTextEvent.A03;
                } else {
                    AnonymousClass700 anonymousClass7002 = (AnonymousClass700) AbstractC93744aC.A0g(immutableList3, interfaceC30110E8w2.AjJ(interfaceC1518978u));
                    C24750yX.A0G(anonymousClass7002, 1);
                    composerEvent2 = anonymousClass7002.A03;
                }
            }
            AbstractC167517se.A02(c137236bs, composerEvent2);
            return;
        }
        if (!(composerEvent instanceof ActivateEvent)) {
            if (!(composerEvent instanceof BackPressEvent)) {
                if (composerEvent instanceof ExpressionClickedEvent) {
                    A01(capabilities, interfaceC1518978u);
                    AbstractC93764aE.A13(interfaceC1518978u, composerEvent, this.A03);
                    return;
                }
                return;
            }
            A01(capabilities, interfaceC1518978u);
            AnonymousClass704 anonymousClass7043 = (AnonymousClass704) interfaceC1518978u.AW9(AnonymousClass704.class);
            C70H c70h2 = (C70H) interfaceC1518978u.AWb(C70H.class);
            A02((C70I) interfaceC1518978u.AWb(C70I.class), interfaceC1518978u, (C70D) interfaceC1518978u.AWb(C70D.class), (C70E) interfaceC1518978u.AWb(C70E.class), this.A03, anonymousClass7043, c70h2, (C1509770r) interfaceC1518978u.AWb(C1509770r.class));
            return;
        }
        A01(capabilities, interfaceC1518978u);
        AnonymousClass704 anonymousClass7044 = (AnonymousClass704) interfaceC1518978u.AW9(AnonymousClass704.class);
        C70H c70h3 = (C70H) interfaceC1518978u.AWb(C70H.class);
        C70I c70i2 = (C70I) interfaceC1518978u.AWb(C70I.class);
        C70E c70e2 = (C70E) interfaceC1518978u.AWb(C70E.class);
        C1509770r c1509770r2 = (C1509770r) interfaceC1518978u.AWb(C1509770r.class);
        C70D c70d2 = (C70D) interfaceC1518978u.AWb(C70D.class);
        InterfaceC30110E8w interfaceC30110E8w3 = this.A03;
        ImmutableList immutableList4 = this.A04;
        C24750yX.A0G(composerEvent, 0);
        C24750yX.A0G(anonymousClass7044, 2);
        C24750yX.A0G(interfaceC30110E8w3, 8);
        C24750yX.A0G(immutableList4, 9);
        Class<?> cls = composerEvent.getClass();
        if (!immutableList4.contains(cls)) {
            A02(c70i2, interfaceC1518978u, c70d2, c70e2, interfaceC30110E8w3, anonymousClass7044, c70h3, c1509770r2);
            return;
        }
        ImmutableList immutableList5 = anonymousClass7044.A01;
        C24750yX.A0C(immutableList5);
        Iterator<E> it = immutableList5.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (C24750yX.areEqual(((AnonymousClass700) it.next()).A03.getClass(), cls)) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = anonymousClass7044.A00;
        if (i2 == -1) {
            i2 = i3;
        }
        interfaceC1518978u.Cvj(new AnonymousClass704(immutableList5, i2, true));
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A01(capabilities, interfaceC1518978u);
    }
}
