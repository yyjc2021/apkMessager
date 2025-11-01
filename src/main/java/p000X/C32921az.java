package p000X;

import java.util.Set;

/* renamed from: X.1az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C32921az implements InterfaceC89484Fk {
    public static final C32921az A00 = new C32921az();

    @Override // p000X.InterfaceC89484Fk
    public Object AJE(C49Z c49z) {
        Set setA03 = c49z.A03(C4AT.class);
        C34151dS c34151dS = C34151dS.A01;
        if (c34151dS == null) {
            synchronized (C34151dS.class) {
                c34151dS = C34151dS.A01;
                if (c34151dS == null) {
                    c34151dS = new C34151dS();
                    C34151dS.A01 = c34151dS;
                }
            }
        }
        return new C32641aP(c34151dS, setA03);
    }
}
