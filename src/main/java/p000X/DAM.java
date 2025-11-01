package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionSelectEvent;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DAM {
    public Handler A00;
    public FbUserSession A01;
    public C273418w A02;
    public CT2 A03;
    public C27059CoA A04;
    public C27060CoB A05;
    public CXV A06;
    public InterfaceC30104E8q A07;
    public C137236bs A08;
    public EBO A09;
    public AtomicBoolean A0A;
    public C0K4 A0B;
    public Function0 A0C;

    public static final void A00(FbUserSession fbUserSession, DAM dam) {
        EBO ebo = dam.A09;
        int spanStart = ebo.getSpanStart(dam.A0B.getValue());
        if (spanStart != -1) {
            AbstractC26583Cg8.A00(dam.A0A, new C22457Alx(spanStart, 24, dam));
            C137236bs c137236bs = dam.A08;
            C24750yX.A0G(EBO.A01(ebo), 0);
            AbstractC167517se.A02(c137236bs, new SuggestionSelectEvent());
            A01(fbUserSession, dam, EBO.A01(ebo));
        }
    }

    public static final void A01(FbUserSession fbUserSession, DAM dam, String str) {
        ThreadKey threadKeyBIw;
        BTS bts;
        List list;
        C22571Anq c22571Anq;
        SecretString secretString;
        InterfaceC30104E8q interfaceC30104E8q = dam.A07;
        String str2 = null;
        if (interfaceC30104E8q != null && (threadKeyBIw = interfaceC30104E8q.BIw()) != null && (bts = (BTS) ((C27074CoR) AbstractC29061Hl.A04(dam.A08.A00, fbUserSession, 83281)).A00.get()) != null && threadKeyBIw.equals(bts.A01) && (list = (List) bts.A00) != null && (c22571Anq = (C22571Anq) AbstractC12100Xa.A0V(list)) != null && (secretString = (SecretString) c22571Anq.A00) != null) {
            str2 = secretString.A00;
        }
        CXV cxv = dam.A06;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        if (cxv.A00.A02(str)) {
            return;
        }
        C26141CTs c26141CTs = cxv.A01;
        SettableFuture settableFutureA0f = C18N.A0f();
        FbUserSession fbUserSessionA02 = C1BN.A02();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320386644459826L);
        if (c26141CTs.A00 == 0) {
            C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
            C20050pB.loadLibrary("torch-code-gen", 16);
            C20050pB.loadLibrary("pytorch_jni_lite", 16);
            c26141CTs.A00 = zA0Q ? 1 : 0;
        }
        C273418w.A0J(c26141CTs.A02, new H8W(c26141CTs, settableFutureA0f, str, str2, 0, zA1X), ((C123945sU) AbstractC165617oR.A0m(c26141CTs.A01, fbUserSessionA02, 131871)).A00());
        if (!C24750yX.areEqual(cxv.A05, str2)) {
            cxv.A00 = new C15490fM(TimeUnit.SECONDS, 30, 30L);
            cxv.A05 = null;
            cxv.A02 = null;
            cxv.A05 = str2;
        }
        ListenableFuture listenableFuture = cxv.A04;
        if (listenableFuture != null) {
            listenableFuture.cancel(zA0Q);
        }
        C4aJ c4aJ = C4aJ.A00;
        cxv.A04 = AbstractRunnableC48392Bg.A00(new C28510Dc0((Function1) new C22611AoV(cxv, 33), 17), C2AA.A02(new C28510Dc0((Function1) new C22481AmL(str, cxv, 39), 17), settableFutureA0f, c4aJ), ExecutionException.class, c4aJ);
    }

    public static final void A02(DAM dam) {
        EBO ebo = dam.A09;
        int spanStart = ebo.getSpanStart(dam.A0B.getValue());
        if (spanStart == -1) {
            spanStart = EBO.A00(ebo);
        }
        String strA00 = dam.A06.A00(AbstractC22356AkH.A0u(dam.A09.getText(), 0, spanStart));
        if (strA00 != null) {
            A03(dam, strA00, spanStart);
        }
    }

    public static final void A03(DAM dam, String str, int i) {
        if (!C24750yX.A0W(" ", 1, str)) {
            str = AbstractC10760Rg.A0N(str, '\u200b');
        }
        EBO ebo = dam.A09;
        if (C24750yX.areEqual(AbstractC22356AkH.A0u(ebo.getText(), i, EBO.A00(ebo)), str) || dam.A05()) {
            return;
        }
        AbstractC26583Cg8.A00(dam.A0A, new C22480AmK(dam, str, i, 2));
    }

    public static final boolean A04(DAM dam) {
        EBO ebo = dam.A09;
        return EBO.A00(ebo) >= 3 && C18O.A0w(ebo.getText(), " ", 0).size() > 1;
    }

    public final boolean A05() {
        CT2 ct2 = this.A03;
        Long l = ct2.A01;
        if (l != null) {
            if (C273418w.A00(ct2.A00) - l.longValue() < 250) {
                return true;
            }
        }
        return this.A04.A00;
    }
}
