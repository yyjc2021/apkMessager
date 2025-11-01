package p000X;

import com.facebook.common.mindeputils.ILogPart;

/* renamed from: X.0fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC15580fX extends AbstractC15570fV implements ILogPart {
    public boolean A00;
    public Exception A01;
    public String A02;
    public boolean A03;

    public abstract String A04();

    @Override // p000X.InterfaceC15560fU
    public void Clg() {
        this.A03 = false;
        this.A02 = null;
        this.A01 = null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return A00(this, true);
    }

    public final String toString() {
        try {
            return A00(this, false);
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static String A00(AbstractC15580fX abstractC15580fX, boolean z) throws Exception {
        String strA04;
        boolean z2;
        if (abstractC15580fX.A03) {
            Exception exc = abstractC15580fX.A01;
            if (z && exc != null) {
                throw exc;
            }
            String str = abstractC15580fX.A02;
            return str == null ? "<NULL>" : str;
        }
        try {
            strA04 = abstractC15580fX.A04();
            e = null;
            z2 = true;
        } catch (Exception e) {
            e = e;
            Class<?> cls = abstractC15580fX.getClass();
            String name = cls.getName();
            String strA0Z = AbstractC10760Rg.A0Z("ToStr_", cls.getSimpleName());
            Object[] objArr = {name};
            if (strA0Z == null) {
                strA0Z = "MinLogError";
            }
            C09990Nr.A01(6, strA0Z, String.format("Failed getting string from %s", objArr), e, 0);
            strA04 = String.format("<Error calling %s >", name);
            z2 = false;
        }
        if (z2 && strA04 == null) {
            throw AnonymousClass001.A0P(String.format("%s.toStr() cannot return null", abstractC15580fX.getClass()));
        }
        if (abstractC15580fX.A00) {
            abstractC15580fX.A01 = e;
            abstractC15580fX.A02 = strA04;
            abstractC15580fX.A03 = true;
        }
        if (!z || e == null) {
            return strA04;
        }
        throw e;
    }

    public AbstractC15580fX(boolean z, boolean z2) {
        super(z2);
        this.A02 = null;
        this.A01 = null;
        this.A03 = false;
        this.A00 = z;
    }

    @Override // p000X.AbstractC15570fV
    public void A03(int i, Object obj, Object obj2) {
    }
}
