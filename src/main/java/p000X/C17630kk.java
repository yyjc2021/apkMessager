package p000X;

import com.facebook.common.mindeputils.ILogPart;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.concurrent.Callable;

/* renamed from: X.0kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17630kk extends AbstractC15580fX {
    public static final C17820l4 A05 = C17820l4.A03(C17630kk.class, new Class[]{Integer.TYPE, Boolean.TYPE, Callable.class, ILogPart.class}, 7);
    public Callable A00;
    public boolean A01;
    public boolean A02;
    public ILogPart A03;
    public ILogPart A04;

    public static InterfaceC15560fU A01(Object obj, Object obj2) {
        C17820l4 c17820l4 = C17790l1.A02;
        return c17820l4.A03 != null ? C17820l4.A01(c17820l4, obj, obj2, 0, 0) : C17820l4.A02(c17820l4, obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    @Override // p000X.AbstractC15580fX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A04() {
        boolean zBooleanValue;
        if (this.A02) {
            zBooleanValue = this.A01;
        } else {
            Callable callable = this.A00;
            if (callable != null) {
                try {
                    Boolean bool = (Boolean) callable.call();
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                        this.A01 = zBooleanValue;
                        this.A02 = true;
                    } else {
                        zBooleanValue = false;
                    }
                } catch (Exception e) {
                    throw AnonymousClass001.A0U(e);
                }
            }
        }
        if (!zBooleanValue) {
            return "";
        }
        ILogPart iLogPart = this.A04;
        return iLogPart != null ? AbstractC15580fX.A00((AbstractC15580fX) iLogPart, true) : "<Log Err: No If LogFrag>";
    }

    @Override // p000X.AbstractC15580fX, p000X.InterfaceC15560fU
    public void Clg() {
        ILogPart iLogPart = this.A04;
        this.A04 = null;
        C17820l4.A04(iLogPart, true);
        super.Clg();
    }

    public C17630kk(Callable callable, String str, Object... objArr) {
        this(callable, (AbstractC15580fX) A01(str, objArr));
    }

    public void newInitWith(int i, boolean z, Callable callable, ILogPart iLogPart) {
        this.A04 = (ILogPart) AnonymousClass066.A00(iLogPart);
        this.A03 = null;
        switch (i) {
            case 103:
                this.A01 = z;
                this.A02 = true;
                AnonymousClass066.A04(callable == null);
                this.A00 = null;
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                this.A01 = false;
                this.A02 = false;
                this.A00 = (Callable) AnonymousClass066.A00(callable);
                return;
            case 105:
                this.A01 = false;
                this.A02 = false;
                AnonymousClass066.A04(callable == null);
                this.A00 = null;
                return;
            default:
                throw new IllegalArgumentException(String.format("ConditionalLogFragment type %d not understood", Integer.valueOf(i)));
        }
    }

    public C17630kk(ILogPart iLogPart) {
        this(105, false, null, iLogPart);
    }

    public C17630kk(boolean z, String str, Object... objArr) {
        this(z, (AbstractC15580fX) A01(str, objArr));
    }

    public C17630kk(int i, boolean z, Callable callable, ILogPart iLogPart) {
        this();
        newInitWith(i, z, callable, iLogPart);
    }

    public C17630kk(boolean z, ILogPart iLogPart) {
        this(103, z, null, iLogPart);
    }

    public C17630kk(String str, Object... objArr) {
        this((AbstractC15580fX) A01(str, objArr));
    }

    public C17630kk(Callable callable, ILogPart iLogPart) {
        this(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, false, callable, iLogPart);
    }

    public C17630kk() {
        super(false, true);
        this.A04 = null;
        this.A03 = null;
    }
}
