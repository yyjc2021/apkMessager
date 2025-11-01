package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GfG */
/* loaded from: classes7.dex */
public final class C34784GfG implements InterfaceC162087iA {
    public final NjN A00 = (NjN) C272118f.A01(132068);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        Class<C34784GfG> cls;
        String str;
        Boolean boolA0g = C18N.A0g();
        try {
            if (c51k.A01()) {
                C1FZ.A00(this.A00.A06(c51k.A00(), MFS.INCOMING));
                boolA0g = true;
            }
        } catch (CancellationException e) {
            e = e;
            cls = C34784GfG.class;
            str = "CancellationException";
            C18960nH.A05(cls, str, e);
            return boolA0g.booleanValue();
        } catch (ExecutionException e2) {
            e = e2;
            cls = C34784GfG.class;
            str = "ExecutionException";
            C18960nH.A05(cls, str, e);
            return boolA0g.booleanValue();
        } catch (Exception e3) {
            e = e3;
            cls = C34784GfG.class;
            str = "Error";
            C18960nH.A05(cls, str, e);
            return boolA0g.booleanValue();
        }
        return boolA0g.booleanValue();
    }
}
