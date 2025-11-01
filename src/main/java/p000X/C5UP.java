package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.5UP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5UP {
    public C0X0 A00;
    public L0J A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public final /* synthetic */ C79Y A06;

    public C5UP(C79Y c79y) {
        this.A06 = c79y;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DialogData{dialogKey=");
        sbA0k.append(this.A04);
        sbA0k.append(", dialogTitle='");
        sbA0k.append(this.A05);
        sbA0k.append('\'');
        sbA0k.append(", dialogContent='");
        sbA0k.append(this.A03);
        sbA0k.append('\'');
        sbA0k.append(", dialogListener=");
        sbA0k.append(this.A01);
        sbA0k.append(", uri='");
        sbA0k.append((String) null);
        sbA0k.append('\'');
        sbA0k.append(", displayContext=");
        sbA0k.append(StrictModeDI.empty);
        sbA0k.append(", dialogToShow=");
        sbA0k.append(1 - this.A02.intValue() != 0 ? "DEFAULT" : "SPINNER");
        return AnonymousClass001.A0f(sbA0k);
    }
}
