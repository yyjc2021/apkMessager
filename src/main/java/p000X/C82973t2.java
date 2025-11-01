package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;

/* renamed from: X.3t2 */
/* loaded from: classes3.dex */
public final class C82973t2 implements Serializable {
    public static final C4MU A00 = new C82983t3();
    public static final long serialVersionUID = 1;
    public final C38791m0 _config;
    public final C38441lR _generatorFactory;
    public final C82993t4 _generatorSettings;
    public final C83003t5 _prefetch;
    public final C4Ue _serializerFactory;
    public final C4N8 _serializerProvider;

    @NeverInline
    public C82973t2(C4MU c4mu, C47P c47p, C38791m0 c38791m0) {
        this._config = c38791m0;
        this._serializerProvider = c47p._serializerProvider;
        this._serializerFactory = c47p._serializerFactory;
        this._generatorFactory = c47p._jsonFactory;
        this._generatorSettings = c4mu == null ? C82993t4.A00 : new C82993t4(c4mu, null);
        this._prefetch = C83003t5.A00;
    }

    private final void A00(C4MK c4mk) {
        this._config.A0H(c4mk);
        C82993t4 c82993t4 = this._generatorSettings;
        C4MU c4muAKc = c82993t4.prettyPrinter;
        if (c4muAKc != null) {
            if (c4muAKc == A00) {
                c4muAKc = null;
            } else if (c4muAKc instanceof InterfaceC875345o) {
                c4muAKc = ((InterfaceC875345o) c4muAKc).AKc();
            }
            c4mk.A0x(c4muAKc);
        }
        AnonymousClass447 anonymousClass447 = c82993t4.rootValueSeparator;
        if (anonymousClass447 != null) {
            if (!(c4mk instanceof C4N6)) {
                throw AnonymousClass001.A0p();
            }
            ((C4N6) c4mk).A01 = anonymousClass447;
        }
    }

    private final void A01(C4MK c4mk, Object obj) throws IOException {
        C38791m0 c38791m0 = this._config;
        if (c38791m0.A0I(EnumC38901mB.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            Closeable closeable = (Closeable) obj;
            try {
                this._prefetch.A00(c4mk, this._serializerProvider.A0c(c38791m0, this._serializerFactory), obj);
            } catch (Exception e) {
                e = e;
            }
            try {
                closeable.close();
            } catch (Exception e2) {
                e = e2;
                closeable = null;
                C38991mN.A0C(c4mk, closeable, e);
                throw C0RU.createAndThrow();
            }
        } else {
            try {
                this._prefetch.A00(c4mk, this._serializerProvider.A0c(c38791m0, this._serializerFactory), obj);
            } catch (Exception e3) {
                C38991mN.A0D(c4mk, e3);
                throw C0RU.createAndThrow();
            }
        }
        c4mk.close();
    }

    public C82973t2 A02() {
        C38791m0 c38791m0 = this._config;
        C4MU c4mu = c38791m0._defaultPrettyPrinter;
        C82993t4 c82993t4 = this._generatorSettings;
        if (c4mu == null) {
            c4mu = A00;
        }
        C82993t4 c82993t42 = c4mu == c82993t4.prettyPrinter ? c82993t4 : new C82993t4(c4mu, c82993t4.rootValueSeparator);
        return c82993t4 == c82993t42 ? this : new C82973t2(c82993t42, this._prefetch, this, c38791m0);
    }

    public String A03(Object obj) {
        try {
            C83043tA c83043tA = new C83043tA(this._generatorFactory.A08());
            try {
                C4MK c4mkA04 = this._generatorFactory.A04(c83043tA);
                A00(c4mkA04);
                A01(c4mkA04, obj);
                C96504fY c96504fY = c83043tA.A00;
                String strA07 = c96504fY.A07();
                c96504fY.A09();
                return strA07;
            } finally {
            }
        } catch (AbstractC79203mA e) {
            throw e;
        } catch (IOException e2) {
            throw C79333mP.A01(e2);
        }
    }

    public void A04(File file, Object obj) throws IOException {
        Integer num = C0RG.A00;
        if (file == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", "outputFile"));
        }
        C4MK c4mkA03 = this._generatorFactory.A03(file, num);
        A00(c4mkA03);
        A01(c4mkA03, obj);
    }

    public C82973t2(C82993t4 c82993t4, C83003t5 c83003t5, C82973t2 c82973t2, C38791m0 c38791m0) {
        this._config = c38791m0;
        this._serializerProvider = c82973t2._serializerProvider;
        this._serializerFactory = c82973t2._serializerFactory;
        this._generatorFactory = c82973t2._generatorFactory;
        this._generatorSettings = c82993t4;
        this._prefetch = c83003t5;
    }

    public C82973t2(C82973t2 c82973t2, C38791m0 c38791m0) {
        this._config = c38791m0;
        this._serializerProvider = c82973t2._serializerProvider;
        this._serializerFactory = c82973t2._serializerFactory;
        this._generatorFactory = c82973t2._generatorFactory;
        this._generatorSettings = c82973t2._generatorSettings;
        this._prefetch = c82973t2._prefetch;
    }

    public C82973t2(C47P c47p, C38791m0 c38791m0) {
        this._config = c38791m0;
        this._serializerProvider = c47p._serializerProvider;
        this._serializerFactory = c47p._serializerFactory;
        this._generatorFactory = c47p._jsonFactory;
        this._generatorSettings = C82993t4.A00;
        this._prefetch = C83003t5.A00;
    }
}
