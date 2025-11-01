package p000X;

import android.os.Handler;
import android.view.KeyEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.draft.event.MessageDraftSavingEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.text.event.ComposerOnKeyDispatchedEvent;
import com.facebook.xapp.messaging.composer.text.event.SelectTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZI implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C26141CTs A03;
    public final InterfaceC30104E8q A04;
    public final C146906tL A05 = new C146906tL();
    public final EBO A06;

    public DZI(C27296CsB c27296CsB) {
        C26141CTs c26141CTs = c27296CsB.A01;
        Preconditions.checkNotNull(c26141CTs);
        this.A03 = c26141CTs;
        this.A04 = c27296CsB.A02;
        EBO ebo = c27296CsB.A03;
        Preconditions.checkNotNull(ebo);
        this.A06 = ebo;
        FbUserSession fbUserSession = c27296CsB.A00;
        Preconditions.checkNotNull(fbUserSession);
        this.A02 = fbUserSession;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{PauseActivityEvent.class, ComposerOnKeyDispatchedEvent.class, TextInputTouchedEvent.class, C74n.class, MessageDraftSavingEvent.class, ResumeActivityEvent.class, UpdateSoftInput.class, SelectTextEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AutoCompleteTextPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        DAM dam;
        EBO ebo;
        ThreadKey threadKeyBIw;
        if (composerEvent instanceof SelectTextEvent) {
            FbUserSession fbUserSession = this.A02;
            dam = (DAM) this.A05.A00;
            AbstractC93764aE.A13(fbUserSession, dam, composerEvent);
            EBO ebo2 = dam.A09;
            int i = ebo2.BCr().A01;
            int i2 = ebo2.BCr().A00;
            InterfaceC30104E8q interfaceC30104E8q = dam.A07;
            if (interfaceC30104E8q == null || (threadKeyBIw = interfaceC30104E8q.BIw()) == null) {
                return;
            }
            if ((!ThreadKey.A0q(threadKeyBIw) && !threadKeyBIw.A1L()) || !((C181618gk) C273418w.A0D(dam.A02)).A01(fbUserSession) || dam.A0A.get() || ebo2.BaJ()) {
                return;
            }
            boolean andSet = dam.A05.A00.getAndSet(false);
            EBO ebo3 = dam.A09;
            int spanStart = ebo3.getSpanStart(dam.A0B.getValue());
            if (spanStart == -1) {
                spanStart = EBO.A00(ebo3);
            }
            if (i == spanStart && i2 == spanStart && DAM.A04(dam)) {
                DAM.A02(dam);
                return;
            }
            if (i >= spanStart && i2 >= spanStart && DAM.A04(dam)) {
                if (i > spanStart || i2 > spanStart) {
                    if (andSet) {
                        DAM.A00(fbUserSession, dam);
                        return;
                    }
                    Handler handler = dam.A00;
                    final Function0 function0 = dam.A0C;
                    handler.postDelayed(new Runnable(function0) { // from class: X.Der
                        public static final String __redex_internal_original_name = "AutoCompleteTextPluginControllerKt$sam$java_lang_Runnable$0";
                        public final /* synthetic */ Function0 A00;

                        {
                            C24750yX.A0G(function0, 1);
                            this.A00 = function0;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.A00.invoke();
                        }
                    }, 100L);
                    return;
                }
                return;
            }
        } else {
            if (composerEvent instanceof TextInputTouchedEvent) {
                DAM dam2 = (DAM) this.A05.A00;
                C24750yX.A0G(dam2, 0);
                dam2.A05.A00.set(true);
                return;
            }
            if (composerEvent instanceof ComposerOnKeyDispatchedEvent) {
                DAM dam3 = (DAM) this.A05.A00;
                ComposerOnKeyDispatchedEvent composerOnKeyDispatchedEvent = (ComposerOnKeyDispatchedEvent) composerEvent;
                boolean zA0Q = C24750yX.A0Q(0, dam3, composerOnKeyDispatchedEvent);
                C27060CoB c27060CoB = dam3.A05;
                KeyEvent keyEvent = composerOnKeyDispatchedEvent.A00;
                C24750yX.A0G(keyEvent, 0);
                if (keyEvent.getAction() == 0) {
                    if (keyEvent.getKeyCode() == 21 || keyEvent.getKeyCode() == 22 || keyEvent.getKeyCode() == 19 || keyEvent.getKeyCode() == 20) {
                        c27060CoB.A00.set(zA0Q);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(composerEvent instanceof C74n) && !(composerEvent instanceof PauseActivityEvent) && !(composerEvent instanceof MessageDraftSavingEvent)) {
                if (composerEvent instanceof ResumeActivityEvent) {
                    DAM dam4 = (DAM) this.A05.A00;
                    C24750yX.A0G(dam4, 0);
                    AbstractC22356AkH.A1W(dam4.A06.A04);
                    ebo = dam4.A09;
                } else {
                    if (!(composerEvent instanceof UpdateSoftInput)) {
                        return;
                    }
                    UpdateSoftInput updateSoftInput = (UpdateSoftInput) composerEvent;
                    dam = (DAM) this.A05.A00;
                    boolean zA0V = C24750yX.A0V(updateSoftInput, dam);
                    if (updateSoftInput.A01) {
                        ebo = dam.A09;
                    } else {
                        ListenableFuture listenableFuture = dam.A06.A04;
                        if (listenableFuture != null) {
                            listenableFuture.cancel(zA0V);
                        }
                    }
                }
                if (EBO.A00(ebo) > 0) {
                    ebo.CrI();
                    return;
                }
                return;
            }
            dam = (DAM) this.A05.A00;
            C24750yX.A0G(dam, 0);
            AbstractC22356AkH.A1W(dam.A06.A04);
        }
        AbstractC26583Cg8.A00(dam.A0A, new C22457Alx(dam.A09.getSpanStart(dam.A0B.getValue()), 25, dam));
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A01) {
            return;
        }
        InterfaceC30104E8q interfaceC30104E8q = this.A04;
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass705.class);
        C26141CTs c26141CTs = this.A03;
        EBO ebo = this.A06;
        FbUserSession fbUserSession = this.A02;
        C146906tL c146906tL = this.A05;
        C24750yX.A0G(c137236bs, 0);
        AbstractC22363AkO.A0u(3, anonymousClass705, c26141CTs, ebo, fbUserSession);
        C24750yX.A0G(c146906tL, 7);
        DAM dam = new DAM();
        dam.A08 = c137236bs;
        dam.A07 = interfaceC30104E8q;
        dam.A09 = ebo;
        dam.A01 = fbUserSession;
        CXV cxv = new CXV();
        cxv.A03 = c137236bs;
        cxv.A01 = c26141CTs;
        cxv.A00 = new C15490fM(TimeUnit.SECONDS, 30, 30L);
        cxv.A06 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dam.A06 = cxv;
        dam.A05 = new C27060CoB();
        CT2 ct2 = new CT2();
        ct2.A00 = AbstractC93734aB.A0d();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dam.A03 = ct2;
        dam.A04 = new C27059CoA();
        dam.A0A = new AtomicBoolean(false);
        dam.A00 = AnonymousClass001.A09();
        dam.A02 = C273318u.A00(68497);
        cxv.A06.add(new C27058Co9(dam));
        dam.A0B = AnonymousClass016.A01(C29675DwU.A00(dam, 24));
        dam.A0C = C29675DwU.A00(dam, 25);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1510771f c1510771fA0d = anonymousClass705.A00;
        if (c1510771fA0d == null) {
            c1510771fA0d = AbstractC22363AkO.A0d(interfaceC1518978u, anonymousClass705);
        }
        DEW dew = new DEW();
        dew.A00 = fbUserSession;
        dew.A01 = dam;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1510771fA0d.A00(dew);
        c146906tL.A00 = dam;
        this.A01 = true;
    }
}
