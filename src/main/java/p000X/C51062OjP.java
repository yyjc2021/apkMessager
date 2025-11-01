package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.OjP */
/* loaded from: classes10.dex */
public final class C51062OjP implements InterfaceC56019RuP {
    public WeakReference A00;
    public final WeakReference A01;
    public final FbUserSession A02;
    public final WeakReference A03;

    public C51062OjP(FbUserSession fbUserSession, InterfaceC56019RuP interfaceC56019RuP, C51061OjO c51061OjO) {
        this.A02 = fbUserSession;
        this.A01 = AbstractC93734aB.A1C(interfaceC56019RuP);
        this.A03 = AbstractC93734aB.A1C(c51061OjO);
    }

    public static InterfaceC56019RuP A00(C51062OjP c51062OjP) {
        return (InterfaceC56019RuP) c51062OjP.A01.get();
    }

    @Override // p000X.InterfaceC56019RuP
    public void BoZ(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.BoZ(enumC105054wK);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Bok(EnumC105054wK enumC105054wK, int i) {
        C24750yX.A0G(enumC105054wK, 0);
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.Bok(enumC105054wK, i);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Bol(EnumC105054wK enumC105054wK, long j) {
        C24750yX.A0G(enumC105054wK, 0);
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.Bol(enumC105054wK, j);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Boz() {
        WeakReference weakReference = this.A00;
        C51070OjX c51070OjX = weakReference != null ? (C51070OjX) weakReference.get() : null;
        C51061OjO c51061OjO = (C51061OjO) this.A03.get();
        if (c51061OjO != null) {
            if (c51070OjX == null) {
                throw AnonymousClass001.A0O();
            }
            int i = c51070OjX.A03;
            List list = c51061OjO.A0D;
            int size = list.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    C51070OjX c51070OjX2 = (C51070OjX) ((Reference) list.get(i2)).get();
                    if (c51070OjX2 != null && c51070OjX2.A03 == i) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    C6F1.A00(list);
                    if (list.size() >= 5) {
                        C51070OjX c51070OjX3 = (C51070OjX) ((Reference) list.get(0)).get();
                        list.remove(0);
                        if (c51070OjX3 != null) {
                            c51070OjX3.Cmn();
                        }
                    }
                    list.add(AbstractC93734aB.A1C(c51070OjX));
                }
            }
        }
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.Boz();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Brf(EnumC105054wK enumC105054wK) {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.Brf(enumC105054wK);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Bz2(List list) {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.Bz2(list);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Bz9(List list) {
        C24750yX.A0G(list, 0);
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.Bz9(list);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void C3U(EnumC52206Pfv enumC52206Pfv, String str, String str2) {
        C24750yX.A0I(str, enumC52206Pfv);
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.C3U(enumC52206Pfv, str, str2);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CJV(Bitmap bitmap) {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CJV(bitmap);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CVp() {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CVp();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CWx() {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CWx();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CXH(int i) {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CXH(i);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CXO(String str, String str2, String str3, String str4) {
        C24750yX.A0G(str, 0);
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CXO(str, str2, str3, str4);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CYW() {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CYW();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CYh() {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CYh();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CYs() {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CYs();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Cdt(int i, int i2) {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.Cdt(i, i2);
        }
    }
}
