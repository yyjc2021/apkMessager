package p000X;

import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import java.io.IOException;

/* renamed from: X.Fg8 */
/* loaded from: classes7.dex */
public final class C32964Fg8 {
    public C273418w A00;

    public final PersistedGLRenderer A00(Object obj, String str) {
        C24750yX.A0G(obj, 0);
        try {
            try {
                C37991kY c37991kY = (C37991kY) C273418w.A0D(this.A00);
                Integer num = C0RG.A0N;
                c37991kY.A0U(EnumC38711ls.ANY, num);
                String strA0T = ((C37991kY) C273418w.A0D(this.A00)).A0T(obj);
                C2N6.A07(strA0T, "data");
                PersistedGLRenderer persistedGLRenderer = new PersistedGLRenderer(strA0T, str);
                ((C47P) C273418w.A0D(this.A00)).A0U(EnumC38711ls.DEFAULT, num);
                return persistedGLRenderer;
            } catch (AbstractC79203mA e) {
                throw new RuntimeException(AbstractC10760Rg.A0Z("Error persisting gl config of class ", AnonymousClass001.A0Y(obj)), e);
            }
        } catch (Throwable th) {
            ((C47P) C273418w.A0D(this.A00)).A0U(EnumC38711ls.DEFAULT, C0RG.A0N);
            throw th;
        }
    }

    public final Object A01(String str, Class cls) {
        C24750yX.A0G(str, 0);
        try {
            try {
                C37991kY c37991kY = (C37991kY) C273418w.A0D(this.A00);
                Integer num = C0RG.A0N;
                c37991kY.A0U(EnumC38711ls.ANY, num);
                Object objA0S = ((C37991kY) C273418w.A0D(this.A00)).A0S(str, cls);
                ((C47P) C273418w.A0D(this.A00)).A0U(EnumC38711ls.DEFAULT, num);
                return objA0S;
            } catch (IOException e) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Error rehydrating gl renderer of class ");
                sbA0k.append(cls);
                throw new RuntimeException(C18P.A0n(" data:", str, sbA0k), e);
            }
        } catch (Throwable th) {
            ((C47P) C273418w.A0D(this.A00)).A0U(EnumC38711ls.DEFAULT, C0RG.A0N);
            throw th;
        }
    }
}
