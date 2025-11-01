package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.AllowFocusOnTextFieldShowingEvent;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import com.facebook.xapp.messaging.composer.text.event.ComposerSendKeyEvent;
import com.facebook.xapp.messaging.composer.text.event.ContentChangedEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import com.facebook.xapp.messaging.composer.text.event.RenderComposerTooltipEvent;
import com.facebook.xapp.messaging.composer.text.event.ReplaceTextEvent;
import com.facebook.xapp.messaging.composer.text.event.SendEmptyTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextChangedEventInternal;
import com.facebook.xapp.messaging.composer.text.event.TextFieldCollapseEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldExpandEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldHiding;
import com.facebook.xapp.messaging.composer.text.event.TextFieldShowing;
import com.facebook.xapp.messaging.composer.text.event.TextInputTypingEvent;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6u0 */
/* loaded from: classes4.dex */
public final class C147296u0 implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final int A02;
    public final C146906tL A03 = new C146906tL();
    public final C146906tL A04;
    public final C146906tL A05;
    public final C146906tL A06;
    public final C146906tL A07;
    public final C146906tL A08;
    public final C146906tL A09;
    public final boolean A0A;
    public final boolean A0B;
    public final int A0C;
    public final FbUserSession A0D;
    public final ThreadKey A0E;
    public final C113775Vj A0F;
    public final InterfaceC162987ji A0G;
    public final C146906tL A0H;
    public final C146906tL A0I;
    public final EBO A0J;
    public final InterfaceC22133AgJ A0K;
    public final Map A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;

    public C147296u0(C147236tu c147236tu) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = false;
        this.A07 = c146906tL;
        C146906tL c146906tL2 = new C146906tL();
        c146906tL2.A00 = "";
        this.A04 = c146906tL2;
        this.A05 = new C146906tL();
        this.A09 = new C146906tL();
        C146906tL c146906tL3 = new C146906tL();
        c146906tL3.A00 = false;
        this.A08 = c146906tL3;
        C146906tL c146906tL4 = new C146906tL();
        c146906tL4.A00 = false;
        this.A0H = c146906tL4;
        C146906tL c146906tL5 = new C146906tL();
        c146906tL5.A00 = false;
        this.A0I = c146906tL5;
        C146906tL c146906tL6 = new C146906tL();
        c146906tL6.A00 = false;
        this.A06 = c146906tL6;
        this.A0L = c147236tu.A08;
        InterfaceC22133AgJ interfaceC22133AgJ = c147236tu.A07;
        Preconditions.checkNotNull(interfaceC22133AgJ);
        this.A0K = interfaceC22133AgJ;
        this.A0F = c147236tu.A04;
        Boolean boolValueOf = Boolean.valueOf(c147236tu.A09);
        Preconditions.checkNotNull(boolValueOf);
        this.A0A = boolValueOf.booleanValue();
        Boolean boolValueOf2 = Boolean.valueOf(c147236tu.A0J);
        Preconditions.checkNotNull(boolValueOf2);
        this.A0U = boolValueOf2.booleanValue();
        Boolean boolValueOf3 = Boolean.valueOf(c147236tu.A0D);
        Preconditions.checkNotNull(boolValueOf3);
        this.A0O = boolValueOf3.booleanValue();
        Boolean boolValueOf4 = Boolean.valueOf(c147236tu.A0I);
        Preconditions.checkNotNull(boolValueOf4);
        this.A0T = boolValueOf4.booleanValue();
        ThreadKey threadKey = c147236tu.A03;
        Preconditions.checkNotNull(threadKey);
        this.A0E = threadKey;
        Boolean boolValueOf5 = Boolean.valueOf(c147236tu.A0E);
        Preconditions.checkNotNull(boolValueOf5);
        this.A0P = boolValueOf5.booleanValue();
        Boolean boolValueOf6 = Boolean.valueOf(c147236tu.A0H);
        Preconditions.checkNotNull(boolValueOf6);
        this.A0S = boolValueOf6.booleanValue();
        FbUserSession fbUserSession = c147236tu.A02;
        Preconditions.checkNotNull(fbUserSession);
        this.A0D = fbUserSession;
        Boolean boolValueOf7 = Boolean.valueOf(c147236tu.A0G);
        Preconditions.checkNotNull(boolValueOf7);
        this.A0R = boolValueOf7.booleanValue();
        Integer numValueOf = Integer.valueOf(c147236tu.A00);
        Preconditions.checkNotNull(numValueOf);
        this.A02 = numValueOf.intValue();
        Boolean boolValueOf8 = Boolean.valueOf(c147236tu.A0B);
        Preconditions.checkNotNull(boolValueOf8);
        this.A0M = boolValueOf8.booleanValue();
        Boolean boolValueOf9 = Boolean.valueOf(c147236tu.A0A);
        Preconditions.checkNotNull(boolValueOf9);
        this.A0B = boolValueOf9.booleanValue();
        InterfaceC162987ji interfaceC162987ji = c147236tu.A05;
        Preconditions.checkNotNull(interfaceC162987ji);
        this.A0G = interfaceC162987ji;
        EBO ebo = c147236tu.A06;
        Preconditions.checkNotNull(ebo);
        this.A0J = ebo;
        Integer numValueOf2 = Integer.valueOf(c147236tu.A01);
        Preconditions.checkNotNull(numValueOf2);
        this.A0C = numValueOf2.intValue();
        Boolean boolValueOf10 = Boolean.valueOf(c147236tu.A0C);
        Preconditions.checkNotNull(boolValueOf10);
        this.A0N = boolValueOf10.booleanValue();
        Boolean boolValueOf11 = Boolean.valueOf(c147236tu.A0F);
        Preconditions.checkNotNull(boolValueOf11);
        this.A0Q = boolValueOf11.booleanValue();
        this.A00 = null;
    }

    public static void A00(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C146906tL c146906tL, C146906tL c146906tL2, AnonymousClass705 anonymousClass705, EBO ebo, C60X c60x, Object obj, String str, int i) {
        c146906tL.A00 = str;
        int length = str.length();
        C146906tL.A01(c146906tL2, AnonymousClass001.A1O(length));
        if (length == 0) {
            AbstractC147246tv.A02(interfaceC1518978u, anonymousClass705, ebo);
        } else {
            CharSequence text = ebo.getText();
            CharSequence charSequenceA0A = AbstractC18130li.A0A(text);
            if (!C24750yX.areEqual(charSequenceA0A.toString(), str)) {
                charSequenceA0A = str;
            } else if (Math.abs(text.length() - length) > 2) {
            }
            C1510871g c1510871g = new C1510871g(anonymousClass705);
            c1510871g.A00(charSequenceA0A);
            c1510871g.A03 = !AbstractC18130li.A0Q(charSequenceA0A);
            c1510871g.A05 = charSequenceA0A.length() > 0;
            interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
            if (!charSequenceA0A.equals(ebo.getText())) {
                ebo.D5M(charSequenceA0A);
            }
        }
        if (AbstractC18130li.A0Q(str) || c60x.A01 != null || length < 2 || i == 0 || !C18O.A1Y(obj, true)) {
            return;
        }
        AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, TextFieldShowing.class, PauseActivityEvent.class, TextChangedEventInternal.class, ComposerSendKeyEvent.class, TextFieldCollapseEvent.class, ActivateText.class, ContentChangedEvent.class, UpdateSoftInput.class, BackPressEvent.class, TextFieldExpandEvent.class, RenderComposerTooltipEvent.class, MessageSentEvent.class, ActivateEvent.class, TextFieldHiding.class, InsertTextEvent.class, C74n.class, AllowFocusOnTextFieldShowingEvent.class, ResumeActivityEvent.class, FocusTextEvent.class, ReplaceTextEvent.class, ClearTextEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "TextPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:383:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0642  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException, TimeoutException {
        C146906tL c146906tL;
        boolean z;
        AnonymousClass705 anonymousClass705;
        boolean z2;
        boolean zValueOf;
        String str;
        boolean z3;
        Integer num;
        CharSequence charSequenceA00;
        String str2;
        if (composerEvent instanceof ActivateText) {
            ActivateText activateText = (ActivateText) composerEvent;
            FbUserSession fbUserSession = this.A0D;
            EBO ebo = this.A0J;
            AnonymousClass705 anonymousClass7052 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
            C70x c70x = (C70x) interfaceC1518978u.AWb(C70x.class);
            Handler handler = (Handler) this.A09.A00;
            Runnable runnable = (Runnable) this.A03.A00;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(activateText, 1);
            C24750yX.A0G(fbUserSession, 3);
            C24750yX.A0G(ebo, 5);
            C24750yX.A0G(anonymousClass7052, 6);
            C24750yX.A0G(handler, 8);
            C24750yX.A0G(runnable, 9);
            if (!AbstractC18130li.A0Q(ebo.getText())) {
                AbstractC93754aD.A1I(c137236bs, C80L.A08);
            }
            AbstractC147246tv.A03(interfaceC1518978u, c137236bs, anonymousClass7052, activateText.expandText);
            handler.removeCallbacks(runnable);
            if (ebo.getText().length() == 0) {
                if (c70x == null || !(!c70x.A01.isEmpty())) {
                    handler.postDelayed(runnable, 4000L);
                    return;
                }
                return;
            }
            return;
        }
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                C60X c60x = (C60X) obj;
                boolean z4 = this.A0P;
                boolean z5 = this.A0O;
                EBO ebo2 = this.A0J;
                AnonymousClass705 anonymousClass7053 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                Object obj2 = this.A07.A00;
                C146906tL c146906tL2 = this.A06;
                C146906tL c146906tL3 = this.A04;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(c60x, 1);
                C24750yX.A0G(ebo2, 5);
                C24750yX.A0G(anonymousClass7053, 6);
                C24750yX.A0G(c146906tL2, 8);
                C24750yX.A0G(c146906tL3, 9);
                if (!z4 || c60x.equals(C60V.A00)) {
                    return;
                }
                C142576lg c142576lg = c60x.A03;
                if (c142576lg == null || (str2 = c142576lg.A00) == null) {
                    str2 = "";
                }
                if (C24750yX.areEqual(c146906tL3.A02(), str2)) {
                    return;
                }
                A00(interfaceC1518978u, c137236bs, c146906tL3, c146906tL2, anonymousClass7053, ebo2, c60x, obj2, str2, z5 ? 1 : 0);
                return;
            }
        }
        if (composerEvent instanceof ContentChangedEvent) {
            AbstractC147246tv.A00((Handler) this.A09.A00, this.A0D, interfaceC1518978u, c137236bs, (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class), this.A0J, (Runnable) this.A03.A00);
            return;
        }
        if (composerEvent instanceof FocusTextEvent) {
            EBO ebo3 = this.A0J;
            C24750yX.A0G(ebo3, 0);
            ebo3.CrI();
            CharSequence text = ebo3.getText();
            if (text.length() > 0) {
                ebo3.D4U(text.length(), text.length());
                return;
            }
            return;
        }
        if (composerEvent instanceof ResumeActivityEvent) {
            c146906tL = this.A07;
        } else {
            if (composerEvent instanceof PauseActivityEvent) {
                AbstractC147246tv.A01((Handler) this.A09.A00, this.A0E, c137236bs, this.A0G, (C1509270l) interfaceC1518978u.AWb(C1509270l.class), this.A07, this.A0J, (Runnable) this.A03.A00, (String) this.A04.A00);
                return;
            }
            if (composerEvent instanceof TextFieldHiding) {
                EBO ebo4 = this.A0J;
                AnonymousClass705 anonymousClass7054 = (AnonymousClass705) interfaceC1518978u.AWb(AnonymousClass705.class);
                C24750yX.A0G(ebo4, 1);
                CharSequence charSequenceA03 = AbstractC29281Ij.A03(ebo4.getText(), true);
                if (anonymousClass7054 == null || (charSequenceA00 = anonymousClass7054.A00()) == null) {
                    charSequenceA00 = "";
                }
                if (charSequenceA03 == null) {
                    C24750yX.A0F(charSequenceA03);
                }
                if (charSequenceA03.length() > 0 || charSequenceA00.length() > 0) {
                    if (anonymousClass7054 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C1510871g c1510871g = new C1510871g(anonymousClass7054);
                    c1510871g.A00(charSequenceA03);
                    interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
                    return;
                }
                return;
            }
            if (composerEvent instanceof BackPressEvent) {
                FbUserSession fbUserSession2 = this.A0D;
                boolean z6 = this.A0M;
                AnonymousClass705 anonymousClass7055 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                Handler handler2 = (Handler) this.A09.A00;
                Runnable runnable2 = (Runnable) this.A03.A00;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(fbUserSession2, 2);
                C24750yX.A0G(anonymousClass7055, 4);
                C24750yX.A0G(handler2, 5);
                C24750yX.A0G(runnable2, 6);
                if (z6 || !AbstractC147246tv.A03(interfaceC1518978u, c137236bs, anonymousClass7055, false)) {
                    return;
                }
                handler2.removeCallbacks(runnable2);
                AbstractC167517se.A00(c137236bs);
                return;
            }
            if (composerEvent instanceof ActivateEvent) {
                Handler handler3 = (Handler) this.A09.A00;
                Runnable runnable3 = (Runnable) this.A03.A00;
                C24750yX.A0G(handler3, 0);
                C24750yX.A0G(runnable3, 1);
                handler3.removeCallbacks(runnable3);
                return;
            }
            if (composerEvent instanceof ComposerSendKeyEvent) {
                ComposerSendKeyEvent composerSendKeyEvent = (ComposerSendKeyEvent) composerEvent;
                EBO ebo5 = this.A0J;
                C24750yX.A0G(composerSendKeyEvent, 0);
                C24750yX.A0G(ebo5, 1);
                ebo5.AOw(composerSendKeyEvent.A00);
                return;
            }
            if (!(composerEvent instanceof TextChangedEventInternal)) {
                if (composerEvent instanceof C74n) {
                    C74n c74n = (C74n) composerEvent;
                    EBO ebo6 = this.A0J;
                    AnonymousClass705 anonymousClass7056 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                    C1509470n c1509470n = (C1509470n) interfaceC1518978u.AWb(C1509470n.class);
                    C113775Vj c113775Vj = this.A0F;
                    int i = this.A0C;
                    boolean z7 = this.A0R;
                    boolean z8 = this.A0S;
                    Map map = this.A0L;
                    C146906tL c146906tL4 = this.A0I;
                    c146906tL = this.A0H;
                    AnonymousClass715 anonymousClass715 = (AnonymousClass715) interfaceC1518978u.AWb(AnonymousClass715.class);
                    C24750yX.A0G(c137236bs, 0);
                    C24750yX.A0G(c74n, 1);
                    C24750yX.A0G(ebo6, 3);
                    C24750yX.A0G(anonymousClass7056, 4);
                    C24750yX.A0G(c146906tL4, 11);
                    C24750yX.A0G(c146906tL, 12);
                    CharSequence text2 = c74n.A01;
                    if (text2 == null) {
                        text2 = ebo6.getText();
                    }
                    CharSequence charSequenceA032 = AbstractC29281Ij.A03(text2, true);
                    if (charSequenceA032 == null) {
                        C24750yX.A0F(charSequenceA032);
                    }
                    if (charSequenceA032.length() == 0) {
                        AbstractC167517se.A02(c137236bs, SendEmptyTextEvent.A03);
                        return;
                    }
                    zValueOf = true;
                    c146906tL4.A00 = true;
                    String strValueOf = String.valueOf(AbstractC09130Jc.A00());
                    String strA01 = c113775Vj != null ? c113775Vj.A01(i) : null;
                    C7JN c7jn = (z8 || c1509470n == null) ? null : c1509470n.A00;
                    if (AnonymousClass812.A00(c137236bs.A00, c7jn)) {
                        str = "text";
                    } else {
                        str = null;
                        if (z7) {
                            str = "xma";
                        }
                    }
                    if ("text".equals(str)) {
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA00);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        AbstractC142176kw.A06(C1BN.A06(interfaceC90234Iy), Integer.valueOf(strValueOf.hashCode()), false);
                    }
                    if (c113775Vj != null) {
                        C24750yX.A0G(strValueOf, 2);
                        if (str != null) {
                            AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                            anonymousClass813.A03(str);
                            String strA00 = c74n.A00();
                            C24750yX.A0C(strA00);
                            anonymousClass813.A04(strA00);
                            new C29698Dwr(c74n.A00, 6).invoke(anonymousClass813);
                            anonymousClass813.A00 = "xma".equals(str) ? 1 : 0;
                            anonymousClass813.A01(strValueOf.hashCode());
                            anonymousClass813.A02(AbstractC18180ln.A0g(strValueOf));
                            AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass813));
                        }
                    }
                    C18960nH.A0F("TextPluginSpec", AbstractC10760Rg.A0k("SendTextEvent for localDataId: ", strValueOf, ", sendType: Text"));
                    AbstractC167517se.A02(c137236bs, AnonymousClass814.A00(C80L.A08));
                    if (anonymousClass715 != null) {
                        z3 = anonymousClass715.A00;
                        anonymousClass715.A00 = false;
                    } else {
                        z3 = false;
                    }
                    C113905Vz c113905Vz = new C113905Vz();
                    c113905Vz.A02 = charSequenceA032;
                    c113905Vz.A0A = strValueOf;
                    c113905Vz.A09 = strA01;
                    c113905Vz.A01 = c7jn;
                    List listA01 = c74n.A01();
                    C24750yX.A0C(listA01);
                    c113905Vz.A0B = listA01;
                    if (!C24750yX.areEqual(c146906tL.A00, true) && map != null) {
                        Iterator it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                            c113905Vz.A01((InterfaceC21907AcR) entryA13.getKey(), (InterfaceC118405he) entryA13.getValue());
                        }
                    }
                    Map mapA02 = c74n.A02();
                    C24750yX.A0C(mapA02);
                    Iterator it2 = mapA02.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(it2);
                        Object key = entryA132.getKey();
                        C24750yX.A0C(key);
                        c113905Vz.A01((InterfaceC21907AcR) key, (InterfaceC118405he) entryA132.getValue());
                    }
                    String strA002 = c74n.A00();
                    C24750yX.A0C(strA002);
                    AbstractC167517se.A02(c137236bs, new SendMessageEvent(c113905Vz, strA002, z3 ? "meta_ai_prompt_sheet" : null));
                    if (text2 == null) {
                        AbstractC147246tv.A02(interfaceC1518978u, anonymousClass7056, ebo6);
                    }
                    c146906tL.A00 = zValueOf;
                }
                if (composerEvent instanceof ClearTextEvent) {
                    EBO ebo7 = this.A0J;
                    AnonymousClass705 anonymousClass7057 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                    C24750yX.A0G(ebo7, 1);
                    C24750yX.A0G(anonymousClass7057, 2);
                    AbstractC147246tv.A02(interfaceC1518978u, anonymousClass7057, ebo7);
                    return;
                }
                if (!(composerEvent instanceof MessageSentEvent)) {
                    if (composerEvent instanceof TextFieldExpandEvent) {
                        FbUserSession fbUserSession4 = this.A0D;
                        anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                        C24750yX.A0G(c137236bs, 0);
                        z2 = true;
                        C24750yX.A0G(fbUserSession4, 1);
                    } else if (composerEvent instanceof TextFieldCollapseEvent) {
                        FbUserSession fbUserSession5 = this.A0D;
                        anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                        z2 = false;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(fbUserSession5, 1);
                    } else {
                        if (composerEvent instanceof InsertTextEvent) {
                            InsertTextEvent insertTextEvent = (InsertTextEvent) composerEvent;
                            EBO ebo8 = this.A0J;
                            C24750yX.A0G(insertTextEvent, 0);
                            C24750yX.A0G(ebo8, 1);
                            ebo8.A7k(insertTextEvent.A00);
                            return;
                        }
                        if (composerEvent instanceof ReplaceTextEvent) {
                            ReplaceTextEvent replaceTextEvent = (ReplaceTextEvent) composerEvent;
                            EBO ebo9 = this.A0J;
                            C24750yX.A0G(replaceTextEvent, 0);
                            C24750yX.A0G(ebo9, 1);
                            ebo9.D5M(replaceTextEvent.A00);
                            return;
                        }
                        if (composerEvent instanceof UpdateSoftInput) {
                            UpdateSoftInput updateSoftInput = (UpdateSoftInput) composerEvent;
                            EBO ebo10 = this.A0J;
                            FbUserSession fbUserSession6 = this.A0D;
                            boolean z9 = this.A0T;
                            boolean z10 = this.A0Q;
                            InterfaceC22133AgJ interfaceC22133AgJ = this.A0K;
                            AnonymousClass704 anonymousClass704 = (AnonymousClass704) interfaceC1518978u.AWb(AnonymousClass704.class);
                            AnonymousClass705 anonymousClass7058 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                            C70x c70x2 = (C70x) interfaceC1518978u.AWb(C70x.class);
                            C24750yX.A0G(c137236bs, 0);
                            C24750yX.A0G(updateSoftInput, 1);
                            C24750yX.A0G(ebo10, 2);
                            C24750yX.A0G(fbUserSession6, 3);
                            C24750yX.A0G(interfaceC22133AgJ, 7);
                            C24750yX.A0G(anonymousClass7058, 9);
                            if (updateSoftInput.A01) {
                                if (z10) {
                                    ebo10.D9b();
                                    return;
                                }
                                return;
                            }
                            if ((anonymousClass704 == null || !anonymousClass704.A02 || (ebo10.getText().length() == 0 && (c70x2 == null || !(!c70x2.A01.isEmpty())))) && interfaceC22133AgJ.BWl(interfaceC1518978u)) {
                                AbstractC147246tv.A03(interfaceC1518978u, c137236bs, anonymousClass7058, false);
                            }
                            if (z9) {
                                if (z10) {
                                    ebo10.BSO();
                                    return;
                                } else {
                                    ebo10.clearFocus();
                                    return;
                                }
                            }
                            return;
                        }
                        if (composerEvent instanceof AllowFocusOnTextFieldShowingEvent) {
                            c146906tL = this.A08;
                        } else {
                            if (!(composerEvent instanceof TextFieldShowing)) {
                                return;
                            }
                            EBO ebo11 = this.A0J;
                            boolean z11 = this.A0T;
                            boolean z12 = this.A0N;
                            boolean z13 = this.A0O;
                            boolean z14 = this.A0U;
                            String str3 = (String) this.A04.A00;
                            Object obj3 = this.A07.A00;
                            c146906tL = this.A08;
                            C24750yX.A0G(c137236bs, 0);
                            C24750yX.A0G(ebo11, 1);
                            C24750yX.A0G(str3, 6);
                            C24750yX.A0G(c146906tL, 8);
                            if (!z11 || z12 || !C24750yX.areEqual(obj3, true)) {
                                return;
                            }
                            if ((str3.length() < 2 || !z13) && !C24750yX.areEqual(c146906tL.A00, true)) {
                                if (z14) {
                                    return;
                                }
                                C1512771z c1512771z = (C1512771z) c137236bs.A01.get(C1512771z.class);
                                if (c1512771z == null || !c1512771z.A00.A04) {
                                    ebo11.clearFocus();
                                    return;
                                }
                                return;
                            }
                            AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                            if (!C24750yX.areEqual(c146906tL.A00, true)) {
                                return;
                            } else {
                                z = false;
                            }
                        }
                    }
                    C24750yX.A0G(anonymousClass705, 2);
                    AbstractC147246tv.A03(interfaceC1518978u, c137236bs, anonymousClass705, z2);
                    return;
                }
                c146906tL = this.A0I;
                z = false;
                C24750yX.A0G(c146906tL, 0);
                zValueOf = Boolean.valueOf(z);
                c146906tL.A00 = zValueOf;
            }
            EBO ebo12 = this.A0J;
            AnonymousClass705 anonymousClass7059 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
            Object obj4 = this.A0I.A00;
            Handler handler4 = (Handler) this.A09.A00;
            RunnableC1511171j runnableC1511171j = (RunnableC1511171j) this.A05.A00;
            C146906tL c146906tL5 = this.A06;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0G(ebo12, 1);
            C24750yX.A0G(anonymousClass7059, 2);
            C24750yX.A0G(handler4, 4);
            C24750yX.A0G(runnableC1511171j, 5);
            C24750yX.A0G(c146906tL5, 6);
            boolean z15 = ebo12.getText().length() > 0;
            boolean zA0Q = AbstractC18130li.A0Q(ebo12.getText());
            boolean z16 = !zA0Q;
            if (!zA0Q) {
                C80L c80l = C80L.A08;
                Integer num2 = C0RG.A00;
                AbstractC167517se.A02(c137236bs, new ComposeMessageUserFlowEvent(c80l, num2, num2));
            }
            Object objA02 = c146906tL5.A00;
            if (objA02 == null) {
                objA02 = c146906tL5.A02();
            }
            if (!((Boolean) objA02).booleanValue() || !z15) {
                Object objA022 = c146906tL5.A00;
                if (objA022 == null) {
                    objA022 = c146906tL5.A02();
                }
                if (!((Boolean) objA022).booleanValue() && !z15 && !C24750yX.areEqual(obj4, true)) {
                    num = C0RG.A01;
                }
                c146906tL5.A00 = Boolean.valueOf(!z15);
                if (z16 == anonymousClass7059.A03 || z15 != anonymousClass7059.A05) {
                    if (C24750yX.areEqual(obj4, true)) {
                        handler4.post(runnableC1511171j);
                        return;
                    }
                    AtomicBoolean atomicBoolean = runnableC1511171j.A00;
                    if (atomicBoolean.get()) {
                        return;
                    }
                    atomicBoolean.set(true);
                    handler4.postDelayed(runnableC1511171j, 200L);
                    return;
                }
                return;
            }
            num = C0RG.A00;
            C24750yX.A0G(num, 0);
            AbstractC167517se.A02(c137236bs, new TextInputTypingEvent(num));
            c146906tL5.A00 = Boolean.valueOf(!z15);
            if (z16 == anonymousClass7059.A03) {
            }
            if (C24750yX.areEqual(obj4, true)) {
            }
        }
        C24750yX.A0G(c146906tL, 0);
        z = true;
        zValueOf = Boolean.valueOf(z);
        c146906tL.A00 = zValueOf;
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A01) {
            return;
        }
        boolean z2 = this.A0A;
        final boolean z3 = this.A0B;
        final int i = this.A02;
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
        C146906tL c146906tL = this.A03;
        C146906tL c146906tL2 = this.A05;
        C146906tL c146906tL3 = this.A09;
        C146906tL c146906tL4 = this.A06;
        C146906tL c146906tL5 = this.A04;
        C146906tL c146906tL6 = this.A07;
        C146906tL c146906tL7 = this.A08;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(anonymousClass705, 5);
        C24750yX.A0G(c146906tL, 6);
        C24750yX.A0G(c146906tL2, 7);
        C24750yX.A0G(c146906tL3, 8);
        C24750yX.A0G(c146906tL4, 9);
        C24750yX.A0G(c146906tL5, 10);
        C24750yX.A0G(c146906tL6, 11);
        C24750yX.A0G(c146906tL7, 12);
        final Context context = c137236bs.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        final WeakReference weakReference = new WeakReference(c137236bs);
        c146906tL.A00 = new Runnable(fbUserSessionA06, weakReference) { // from class: X.71i
            public static final String __redex_internal_original_name = "Delegate";
            public final FbUserSession A00;
            public final WeakReference A01;

            {
                C24750yX.A0G(fbUserSessionA06, 1);
                this.A00 = fbUserSessionA06;
                this.A01 = weakReference;
            }

            @Override // java.lang.Runnable
            public void run() {
                C137236bs c137236bs2 = (C137236bs) this.A01.get();
                if (c137236bs2 != null) {
                    AbstractC167517se.A02(c137236bs2, TextFieldCollapseEvent.A03);
                }
            }
        };
        c146906tL2.A00 = new RunnableC1511171j(new WeakReference(c137236bs));
        c146906tL3.A00 = new Handler(Looper.getMainLooper());
        c146906tL4.A00 = true;
        c146906tL5.A00 = "";
        c146906tL6.A00 = false;
        c146906tL7.A00 = false;
        C1510771f c1510771f = anonymousClass705.A00;
        if (c1510771f == null) {
            c1510771f = new C1510771f(new TextWatcher[0]);
            C1510871g c1510871g = new C1510871g(anonymousClass705);
            c1510871g.A00 = c1510771f;
            interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
        }
        c1510771f.A00((AbstractC152337Aq) C272118f.A01(66291));
        if (z2) {
            c1510771f.A00(new TextWatcher(context, i, z3) { // from class: X.2wE
                public final C54212bL A00;

                {
                    this.A00 = new C54212bL(context, null, null, -1, -1, i, -1, 1, -1, false, false, false, false, z3, false, true);
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (editable != null) {
                        C54212bL c54212bL = this.A00;
                        c54212bL.A03(editable);
                        c54212bL.A02(editable);
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }
            });
        }
        c1510771f.A00(new C1511371l(c137236bs));
        this.A01 = true;
    }
}
