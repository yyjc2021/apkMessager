package p000X;

import android.os.Message;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fury.context.ReqContext;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class RWX implements Runnable, InterfaceC08400Fb {
    public static final C4B0 A09 = new C1Bo();
    public static final AtomicInteger A0A = new AtomicInteger();
    public static final String __redex_internal_original_name = "LightweightAppChoreographerTask";
    public int A00;
    public C54039Qmn A01;
    public C0NH A02;
    public C1E4 A03;
    public ReqContext A04;
    public Integer A05;
    public String A06;
    public ExecutorService A07;
    public boolean A08;

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        return this.A03;
    }

    @Override // p000X.InterfaceC08400Fb
    public String getRunnableName() {
        return StringFormatUtil.formatStrLocaleSafe("LightweightAppChoreographerTask(%s)", C08390Fa.A01(this.A03));
    }

    @Override // java.lang.Runnable
    public void run() throws ExecutionException, InterruptedException {
        C1E4 c1e4 = this.A03;
        c1e4.run();
        Message messageObtain = Message.obtain();
        messageObtain.what = this.A08 ? 9 : 8;
        messageObtain.obj = this.A07;
        this.A01.A05(messageObtain);
        if (c1e4.isCancelled()) {
            return;
        }
        try {
            c1e4.get();
        } catch (InterruptedException e) {
            AnonymousClass001.A16();
            throw AnonymousClass001.A0U(e);
        } catch (ExecutionException e2) {
            this.A02.softReport("ChoreographerException", e2);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LightweightAppChoreographerTask{id=");
        sbA0k.append(this.A00);
        sbA0k.append(", description='");
        AbstractC50866Og1.A1T(sbA0k, this.A06);
        sbA0k.append(AbstractC165597oP.A00(119));
        sbA0k.append(AbstractC52969PwV.A00(this.A05));
        sbA0k.append(", executorService=");
        sbA0k.append(this.A07);
        sbA0k.append(", isIdleTask=");
        sbA0k.append(this.A08);
        return AnonymousClass001.A0f(sbA0k);
    }
}
