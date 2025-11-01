package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.facebook.xapp.messaging.composer.replacement.event.EnterBulkDeleteEvent;
import com.facebook.xapp.messaging.composer.replacement.event.ResetComposerReplacementEvent;
import com.facebook.xapp.messaging.message.multiselect.bottomsheet.BulkDeleteBottomDialogFragment;
import com.facebook.xapp.messaging.message.multiselect.event.ExitBulkDeleteEvent;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6te */
/* loaded from: classes4.dex */
public final class C147096te implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final View A02;
    public final FbUserSession A03;
    public final C146776t8 A04;
    public final C146766t7 A05;
    public final ThreadKey A06;
    public final C146906tL A07;
    public final C146906tL A08;
    public final InterfaceC44593KzD A09;
    public final InterfaceC90084Ig A0A;

    /* JADX WARN: Multi-variable type inference failed */
    public C147096te(C147066tb c147066tb) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = 0;
        this.A07 = c146906tL;
        C146906tL c146906tL2 = new C146906tL();
        c146906tL2.A00 = 0L;
        this.A08 = c146906tL2;
        ThreadKey threadKey = c147066tb.A04;
        ThreadKey threadKey2 = threadKey;
        if (threadKey != null) {
            this.A06 = threadKey;
            C146766t7 c146766t7 = c147066tb.A03;
            threadKey2 = c146766t7;
            if (c146766t7 != 0) {
                this.A05 = c146766t7;
                InterfaceC90084Ig interfaceC90084Ig = c147066tb.A06;
                threadKey2 = interfaceC90084Ig;
                if (interfaceC90084Ig != 0) {
                    this.A0A = interfaceC90084Ig;
                    View view = c147066tb.A00;
                    threadKey2 = view;
                    if (view != 0) {
                        this.A02 = view;
                        C146776t8 c146776t8 = c147066tb.A02;
                        threadKey2 = c146776t8;
                        if (c146776t8 != 0) {
                            this.A04 = c146776t8;
                            FbUserSession fbUserSession = c147066tb.A01;
                            threadKey2 = fbUserSession;
                            if (fbUserSession != 0) {
                                this.A03 = fbUserSession;
                                InterfaceC44593KzD interfaceC44593KzD = c147066tb.A05;
                                threadKey2 = interfaceC44593KzD;
                                if (interfaceC44593KzD != 0) {
                                    this.A09 = interfaceC44593KzD;
                                    this.A00 = null;
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        Preconditions.checkNotNull(threadKey2);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x011d A[PHI: r1
      0x011d: PHI (r1v24 boolean) = (r1v15 boolean), (r1v25 boolean) binds: [B:108:0x011b, B:106:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(View view, FbUserSession fbUserSession, C146776t8 c146776t8, C146766t7 c146766t7, ThreadKey threadKey, Capabilities capabilities, C137236bs c137236bs, C146906tL c146906tL, CtaClickEvent ctaClickEvent, InterfaceC44593KzD interfaceC44593KzD, InterfaceC90084Ig interfaceC90084Ig, Integer num) {
        Map mapA0E;
        boolean z;
        C24750yX.A0G(capabilities, 0);
        C18Q.A0J(1, c137236bs, ctaClickEvent, interfaceC90084Ig, view);
        AbstractC93764aE.A14(fbUserSession, threadKey, interfaceC44593KzD);
        AbstractC93744aC.A1L(c146776t8, 8, c146766t7);
        C24750yX.A0G(c146906tL, 11);
        if (InterfaceC1519178w.A00(ctaClickEvent) != C6FS.A0N || num == null) {
            return;
        }
        C146766t7.A00(c146766t7, threadKey, "multi_select_view_delete", null, AbstractC93754aD.A0A((Number) c146906tL.A00));
        KI1 ki1 = new KI1(fbUserSession, c146766t7, threadKey, c137236bs, c146906tL);
        C167247rx c167247rx = (C167247rx) C1C7.A02(null, fbUserSession, 68557);
        Number number = (Number) c146906tL.A00;
        long jLongValue = number != null ? number.longValue() : 0L;
        C130516Cf c130516Cf = (C130516Cf) ((C67G) C273418w.A0D(c167247rx.A01)).Aid(threadKey).A02.get();
        if (c130516Cf == null || (mapA0E = c130516Cf.A00) == null) {
            mapA0E = C05A.A0E();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        boolean zA00 = capabilities.A00(122);
        boolean zA002 = capabilities.A00(102);
        Iterator itA12 = AnonymousClass001.A12(mapA0E);
        boolean z2 = false;
        int i = 0;
        int i2 = 0;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (((C31771EsO) entryA13.getValue()).A02) {
                arrayListA0t.add(entryA13.getKey());
                arrayListA0t2.add(((C31771EsO) entryA13.getValue()).A00);
                if (zA00) {
                    zA00 = ((C31771EsO) entryA13.getValue()).A03;
                    if (AbstractC204189md.A00((InterfaceC164647mX) ((C31771EsO) entryA13.getValue()).A00)) {
                        boolean z3 = ((C31771EsO) entryA13.getValue()).A01;
                        if (!z2) {
                            z2 = z3;
                            if (!zA002) {
                                zA002 = z3 ? false : true;
                                if (((C31771EsO) entryA13.getValue()).A01) {
                                    i++;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (zA00) {
            z = true;
            if (i2 != 0) {
                z = false;
                if (i2 == 0) {
                    if (z2) {
                        zA002 = true;
                        if (z) {
                            zA002 = false;
                        }
                    }
                }
            }
        }
        C7JH c7jh = new C7JH();
        c7jh.A02 = arrayListA0t;
        c7jh.A03 = arrayListA0t2;
        c7jh.A04 = z;
        c7jh.A05 = zA002;
        c7jh.A00 = i;
        c7jh.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C59272TlG c59272TlG = new C59272TlG(view, c146776t8, threadKey, c137236bs, interfaceC44593KzD, ki1, c167247rx, c7jh, jLongValue);
        C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ != null) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            int size = c7jh.A02.size();
            boolean z4 = c7jh.A04;
            boolean z5 = c7jh.A05;
            BulkDeleteBottomDialogFragment bulkDeleteBottomDialogFragment = new BulkDeleteBottomDialogFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("selected_message_count_arg", size);
            bundleA0G.putBoolean("should_show_delete_for_everyone_arg", z4);
            bundleA0G.putBoolean("should_show_delete_for_you_arg", z5);
            bulkDeleteBottomDialogFragment.setArguments(bundleA0G);
            bulkDeleteBottomDialogFragment.A0x(c0x0BjJ, "BulkDeleteBottomDialog");
            AbstractC12000Wq.A01(bulkDeleteBottomDialogFragment, "on_delete_for_everyone", new C22461Am1(c59272TlG, 43));
            AbstractC12000Wq.A01(bulkDeleteBottomDialogFragment, "on_delete_for_me", new C22461Am1(c59272TlG, 44));
            AbstractC12000Wq.A01(bulkDeleteBottomDialogFragment, "on_back_press", new C22461Am1(c59272TlG, 45));
        }
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, EnterBulkDeleteEvent.class, CtaClickEvent.class, ExitBulkDeleteEvent.class, BackPressEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "BulkDeletePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof EnterBulkDeleteEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            C70N c70n = (C70N) InterfaceC1518978u.A00(interfaceC1518978u, C70N.class);
            EnterBulkDeleteEvent enterBulkDeleteEvent = (EnterBulkDeleteEvent) composerEvent;
            C146766t7 c146766t7 = this.A05;
            ThreadKey threadKey = this.A06;
            C146906tL c146906tL = this.A07;
            C146906tL c146906tL2 = this.A08;
            C18Q.A0J(0, c137236bs, c70n, enterBulkDeleteEvent, c146766t7);
            AbstractC93764aE.A14(threadKey, c146906tL, c146906tL2);
            Context context = c137236bs.A00;
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
            if (enterBulkDeleteEvent.A01) {
                C146766t7.A00(c146766t7, threadKey, "multi_select_view_select", null, AbstractC93754aD.A0A((Number) c146906tL2.A00));
            }
            if (c70n.A00 == 0) {
                AbstractC167517se.A02(c137236bs, DeactivateAllEvent.A03);
            }
            int i = enterBulkDeleteEvent.A00;
            Integer numValueOf = Integer.valueOf(i);
            c146906tL.A00 = numValueOf;
            C74D c74d = new C74D();
            c74d.A0E = 0L;
            c74d.A03(i > 0 ? C18O.A0f(context, numValueOf, 2132019501) : context.getString(2132019502));
            c74d.A02 = i > 0 ? 6 : 4;
            c74d.A04(C6FS.A0N.actionName);
            C272118f.A01(68559);
            C24750yX.A0G(fbUserSessionA0M, 0);
            if (threadKey.A15() && C18N.A1X(C1CO.A03(), 72340851426400268L)) {
                c74d.A0B = context.getString(2132019503);
            }
            interfaceC1518978u.Cvj(new C70N(new C142566lf(c74d), 19));
            return;
        }
        if (composerEvent instanceof BackPressEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            C70N c70n2 = (C70N) interfaceC1518978u.AW9(C70N.class);
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(c70n2, 1);
            if (c70n2.A00 == 19) {
                AbstractC167517se.A02(c137236bs, ExitBulkDeleteEvent.A00);
                AbstractC167517se.A00(c137236bs);
                return;
            }
            return;
        }
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            InterfaceC90084Ig interfaceC90084Ig = this.A0A;
            A00(this.A02, this.A03, this.A04, this.A05, this.A06, capabilities, c137236bs, this.A08, (CtaClickEvent) composerEvent, this.A09, interfaceC90084Ig, (Integer) this.A07.A00);
            return;
        }
        if (!(composerEvent instanceof ExitBulkDeleteEvent)) {
            if (composerEvent instanceof DataSourceComposerEvent) {
                Object obj = ((DataSourceComposerEvent) composerEvent).A00;
                if (obj instanceof C60X) {
                    if (!this.A01) {
                        this.A01 = true;
                    }
                    C146906tL c146906tL3 = this.A08;
                    C24750yX.A0G((C60X) obj, 0);
                    C24750yX.A0G(c146906tL3, 1);
                    c146906tL3.A00 = Long.valueOf(r3.A04.size() + 1);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.A01) {
            this.A01 = true;
        }
        C70N c70n3 = (C70N) InterfaceC1518978u.A00(interfaceC1518978u, C70N.class);
        FbUserSession fbUserSession = this.A03;
        ThreadKey threadKey2 = this.A06;
        C146766t7 c146766t72 = this.A05;
        C146906tL c146906tL4 = this.A08;
        C18Q.A0J(0, c137236bs, c70n3, fbUserSession, threadKey2);
        AbstractC93754aD.A1M(c146766t72, c146906tL4);
        if (c70n3.A00 == 19) {
            C146766t7.A00(c146766t72, threadKey2, "multi_select_view_cancel", null, AbstractC93754aD.A0A((Number) c146906tL4.A00));
            ((C67G) C1C7.A02(null, fbUserSession, 68558)).Aid(threadKey2).A01.A00(C130516Cf.A01);
            AbstractC167517se.A02(c137236bs, ResetComposerReplacementEvent.A00);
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
