package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DWX implements InterfaceC144396ol {
    public Context A00;
    public C2ON A01;
    public FbUserSession A02;
    public C62082rd A03;
    public AbstractC90674Kz A04;
    public InterfaceC875145m A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public CUR A0A;
    public C23109AxG A0B;
    public ThreadKey A0C;
    public EBH A0D;
    public InterfaceC90084Ig A0E;
    public AtomicBoolean A0F;
    public AtomicBoolean A0G;
    public Function0 A0H;
    public Function0 A0I;
    public boolean A0J;
    public boolean A0K;

    @Override // p000X.InterfaceC144396ol
    public void AS0(String str, String str2) {
    }

    @Override // p000X.InterfaceC144396ol
    public C74E BJJ() {
        int iIntValue = this.A0B.A09.intValue();
        if (iIntValue == 2) {
            return C74E.A02;
        }
        if (iIntValue == 1) {
            return C74E.A04;
        }
        if (iIntValue == 0) {
            return C74E.A03;
        }
        throw C18N.A16();
    }

    @Override // p000X.InterfaceC144396ol
    public boolean Bcd() {
        return false;
    }

    @Override // p000X.InterfaceC144396ol
    public void Bpz() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC144396ol
    public void CFP() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC144396ol
    public void CFQ() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC144396ol
    public void CFW(boolean z) {
    }

    @Override // p000X.InterfaceC144396ol
    public void CcR(boolean z) {
        Object value;
        E6D e6d;
        List list;
        BRU bru;
        InterfaceC21908AcS interfaceC21908AcS;
        String str;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        String str2;
        boolean z5;
        boolean z6;
        C0WC c0wc = this.A0B.A0D;
        do {
            value = c0wc.getValue();
            C23938BRp c23938BRp = (C23938BRp) value;
            e6d = c23938BRp.A01;
            list = c23938BRp.A06;
            bru = c23938BRp.A02;
            interfaceC21908AcS = c23938BRp.A03;
            str = c23938BRp.A05;
            z2 = c23938BRp.A0C;
            z3 = c23938BRp.A09;
            i = c23938BRp.A00;
            z4 = c23938BRp.A08;
            str2 = c23938BRp.A04;
            z5 = c23938BRp.A0B;
            z6 = c23938BRp.A07;
            C24750yX.A0I(e6d, list);
        } while (!c0wc.AH4(value, new C23938BRp(e6d, bru, interfaceC21908AcS, str, str2, list, i, z2, z3, z, z4, z5, z6)));
    }

    @Override // p000X.InterfaceC144396ol
    public void Cvc(String str) {
    }

    @Override // p000X.InterfaceC144396ol
    public void DET(C74E c74e) {
    }

    @Override // p000X.InterfaceC144396ol
    public boolean DEV() {
        return false;
    }
}
