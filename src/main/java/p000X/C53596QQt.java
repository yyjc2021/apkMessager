package p000X;

import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QQt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53596QQt {
    public List A00;
    public List A01;
    public List A02;
    public List A03;

    public C53596QQt() {
        Float fA0o = AbstractC22355AkG.A0o();
        int i = 0;
        ArrayList arrayListA0u = AnonymousClass001.A0u(6);
        int i2 = 0;
        loop0: while (true) {
            float f = 1.0f;
            do {
                AbstractC50863Ofy.A1S(arrayListA0u, f);
                i2++;
                if (i2 >= 6) {
                    break loop0;
                } else {
                    f = 0.0f;
                }
            } while (i2 >= 2);
        }
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(6);
        int i3 = 0;
        do {
            arrayListA0u2.add(fA0o);
            i3++;
        } while (i3 < 6);
        ArrayList arrayListA0u3 = AnonymousClass001.A0u(6);
        int i4 = 0;
        do {
            arrayListA0u3.add(fA0o);
            i4++;
        } while (i4 < 6);
        ArrayList arrayListA0u4 = AnonymousClass001.A0u(6);
        do {
            arrayListA0u4.add(fA0o);
            i++;
        } while (i < 6);
        this.A00 = arrayListA0u;
        this.A02 = arrayListA0u2;
        this.A03 = arrayListA0u3;
        this.A01 = arrayListA0u4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53596QQt) {
                C53596QQt c53596QQt = (C53596QQt) obj;
                if (!C24750yX.areEqual(this.A00, c53596QQt.A00) || !C24750yX.areEqual(this.A02, c53596QQt.A02) || !C24750yX.areEqual(this.A03, c53596QQt.A03) || !C24750yX.areEqual(this.A01, c53596QQt.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, C18N.A06(this.A00))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BlobOpacities(defaultState=");
        sbA0k.append(this.A00);
        sbA0k.append(", listeningState=");
        sbA0k.append(this.A02);
        sbA0k.append(", respondingState=");
        sbA0k.append(this.A03);
        sbA0k.append(", disconnectedState=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
