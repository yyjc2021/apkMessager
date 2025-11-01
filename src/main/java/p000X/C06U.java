package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

/* renamed from: X.06U */
/* loaded from: classes.dex */
public final class C06U implements InterfaceC09200Jj {
    public static C06U A00;

    public static synchronized C06U A00() {
        C06U c06u;
        c06u = A00;
        if (c06u == null) {
            c06u = new C06U();
            A00 = c06u;
        }
        return c06u;
    }

    private void A01(C066006y c066006y, Writer writer) throws IOException {
        ArrayList arrayList = c066006y.A00;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                writer.write(44);
            }
            A03(writer, arrayList.get(i), null);
        }
    }

    private void A02(C06T c06t, Writer writer) throws IOException {
        int i = c06t.A00;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                writer.write(44);
            }
            String strA0G = c06t.A0G(i2);
            writer.write(34);
            int length = strA0G.length();
            for (int i3 = 0; i3 < length; i3++) {
                C0I9.A00(writer, strA0G.charAt(i3));
            }
            writer.write(34);
            writer.write(58);
            A03(writer, c06t.A0E(i2), strA0G);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ad  */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Jj] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0Jj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(Writer writer, Object obj, String str) throws IOException {
        int i;
        Object obj2;
        Class<?> cls;
        int i2;
        String str2;
        if (obj != null) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                i2 = 34;
                writer.write(34);
                int length = str3.length();
                for (int i3 = 0; i3 < length; i3++) {
                    C0I9.A00(writer, str3.charAt(i3));
                }
            } else {
                if (obj instanceof Number) {
                    ((C0IA) C0IA.A01.get()).A00(writer, (Number) obj);
                    return;
                }
                if (obj instanceof Boolean) {
                    str2 = ((Boolean) obj).booleanValue() ? "true" : "false";
                } else {
                    if (!(obj instanceof C0n4)) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("The type ", obj.getClass().toString(), " is not supported", str != null ? AbstractC10760Rg.A0k(" (found in key '", str, "')") : ""));
                    }
                    C0n4 c0n4 = (C0n4) obj;
                    C0JM c0jm = c0n4.A03;
                    if (c0jm != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= c0jm.A00) {
                                break;
                            } else if (c0jm.A02[i4].equals(C06U.class)) {
                                i = i4 >= 0 ? c0jm.A01[i4] : 0;
                            } else {
                                i4++;
                            }
                        }
                        Object obj3 = this;
                        obj2 = c0n4.A02;
                        if (obj2 != null) {
                            obj3 = obj2;
                        }
                        cls = obj3.getClass();
                        if (!cls.equals(C06U.class) && i == 0) {
                            C06U c06u = this;
                            ?? r0 = c0n4.A02;
                            if (r0 != 0) {
                                c06u = r0;
                            }
                            c06u.AQq(c0n4, writer);
                            return;
                        }
                        if ((i & 1) != 0) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Unsupported encoder=");
                            sbA0k.append(cls);
                            sbA0k.append(", flags=");
                            sbA0k.append(i);
                            throw AnonymousClass001.A0Q(" combination", sbA0k);
                        }
                        i2 = 34;
                        writer.write(34);
                        C0I9 c0i9 = new C0I9(writer);
                        C06U c06u2 = this;
                        try {
                            ?? r02 = c0n4.A02;
                            if (r02 != 0) {
                                c06u2 = r02;
                            }
                            c06u2.AQq(c0n4, c0i9);
                        } finally {
                            c0i9.flush();
                        }
                    } else {
                        Object obj32 = this;
                        obj2 = c0n4.A02;
                        if (obj2 != null) {
                        }
                        cls = obj32.getClass();
                        if (!cls.equals(C06U.class)) {
                        }
                        if ((i & 1) != 0) {
                        }
                    }
                }
            }
            writer.write(i2);
            return;
        }
        str2 = StrictModeDI.empty;
        writer.write(str2);
    }

    public void A04(C0n4 c0n4, Writer writer) throws IOException {
        if (c0n4 instanceof C06T) {
            A02((C06T) c0n4, writer);
        } else {
            A01((C066006y) c0n4, writer);
        }
    }

    @Override // p000X.InterfaceC09200Jj
    public void AQq(C0n4 c0n4, Writer writer) {
        int i;
        if (c0n4 instanceof C06T) {
            writer.write(123);
            A02((C06T) c0n4, writer);
            i = AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
        } else {
            writer.write(91);
            A01((C066006y) c0n4, writer);
            i = 93;
        }
        writer.write(i);
    }
}
