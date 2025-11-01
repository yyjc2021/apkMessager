package p000X;

import android.text.Selection;
import android.view.KeyEvent;

/* renamed from: X.6sR */
/* loaded from: classes4.dex */
public final class C146356sR implements EBO {
    public boolean A00;
    public final C52052Sj A01;
    public final C52052Sj A02;
    public final C52052Sj A03;
    public final C52052Sj A04;
    public final C52052Sj A05;
    public final C52052Sj A06;
    public final C52052Sj A07;
    public final C52052Sj A08;
    public final C52052Sj A09;
    public final C52052Sj A0A;
    public final C52052Sj A0B;
    public final C52052Sj A0C;
    public final C52052Sj A0D;

    public C146356sR(C41681s6 c41681s6) {
        C52052Sj c52052SjNewEventTrigger = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -430503342);
        C52052Sj c52052SjNewEventTrigger2 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", 2092727750);
        C52052Sj c52052SjNewEventTrigger3 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", 1008096338);
        C52052Sj c52052SjNewEventTrigger4 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -537896591);
        C52052Sj c52052SjNewEventTrigger5 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", 663828400);
        C52052Sj c52052SjNewEventTrigger6 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -50354224);
        C52052Sj c52052SjNewEventTrigger7 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -628117885);
        C52052Sj c52052SjNewEventTrigger8 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", 777001128);
        C52052Sj c52052SjNewEventTrigger9 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -122250828);
        C52052Sj c52052SjNewEventTrigger10 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -1410879082);
        C52052Sj c52052SjNewEventTrigger11 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -1517117175);
        C52052Sj c52052SjNewEventTrigger12 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -545605875);
        C52052Sj c52052SjNewEventTrigger13 = C1GB.newEventTrigger(c41681s6, "ComposerTextInput", -719101639);
        this.A05 = c52052SjNewEventTrigger;
        this.A0C = c52052SjNewEventTrigger2;
        this.A09 = c52052SjNewEventTrigger3;
        this.A0A = c52052SjNewEventTrigger4;
        this.A02 = c52052SjNewEventTrigger5;
        this.A01 = c52052SjNewEventTrigger6;
        this.A06 = c52052SjNewEventTrigger7;
        this.A0D = c52052SjNewEventTrigger8;
        this.A08 = c52052SjNewEventTrigger9;
        this.A03 = c52052SjNewEventTrigger10;
        this.A0B = c52052SjNewEventTrigger11;
        this.A07 = c52052SjNewEventTrigger12;
        this.A04 = c52052SjNewEventTrigger13;
    }

    @Override // p000X.EBO
    public void A7k(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        C7sY c7sYBCr = BCr();
        int i = c7sYBCr.A01;
        int length = i + charSequence.length();
        C52052Sj c52052Sj = this.A08;
        int i2 = c7sYBCr.A00;
        C207609tD c207609tD = new C207609tD();
        c207609tD.A02 = charSequence;
        c207609tD.A01 = i;
        c207609tD.A00 = i2;
        c207609tD.A03 = false;
        c52052Sj.A00(c207609tD, new Object[0]);
        C52052Sj c52052Sj2 = this.A0A;
        AnonymousClass816 anonymousClass816 = new AnonymousClass816();
        anonymousClass816.A01 = length;
        anonymousClass816.A00 = length;
        c52052Sj2.A00(anonymousClass816, new Object[0]);
    }

    @Override // p000X.EBO
    public void AOw(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        C52052Sj c52052Sj = this.A02;
        C205449os c205449os = new C205449os();
        c205449os.A00 = keyEvent;
        c52052Sj.A00(c205449os, new Object[0]);
    }

    @Override // p000X.EBO
    public int AwA() {
        Number number = (Number) this.A03.A00(new Ca4(), new Object[0]);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    @Override // p000X.EBO
    public C7sY BCr() {
        CharSequence text = getText();
        int selectionStart = Selection.getSelectionStart(text);
        int selectionEnd = Selection.getSelectionEnd(text);
        return (selectionStart < 0 || selectionEnd < 0) ? new C7sY(text.length(), text.length()) : selectionStart > selectionEnd ? new C7sY(selectionEnd, selectionStart) : new C7sY(selectionStart, selectionEnd);
    }

    @Override // p000X.EBO
    public void BSO() {
        this.A06.A00(new C1720781j(), new Object[0]);
    }

    @Override // p000X.EBO
    public boolean BaJ() {
        return this.A00;
    }

    @Override // p000X.EBO
    public void CqE(CharSequence charSequence, int i, int i2, boolean z) {
        C24750yX.A0G(charSequence, 2);
        this.A00 = true;
        C52052Sj c52052Sj = this.A08;
        C207609tD c207609tD = new C207609tD();
        c207609tD.A02 = charSequence;
        c207609tD.A01 = i;
        c207609tD.A00 = i2;
        c207609tD.A03 = z;
        c52052Sj.A00(c207609tD, new Object[0]);
        this.A00 = false;
    }

    @Override // p000X.EBO
    public void CrI() {
        this.A09.A00(new Ca5(), C18N.A1Z());
    }

    @Override // p000X.EBO
    public void D4U(int i, int i2) {
        this.A00 = true;
        C52052Sj c52052Sj = this.A0A;
        AnonymousClass816 anonymousClass816 = new AnonymousClass816();
        anonymousClass816.A01 = i;
        anonymousClass816.A00 = i2;
        c52052Sj.A00(anonymousClass816, new Object[0]);
        this.A00 = false;
    }

    @Override // p000X.EBO
    public void D4p(int i, int i2, Object obj) {
        C24750yX.A0G(obj, 0);
        this.A00 = true;
        C52052Sj c52052Sj = this.A0B;
        C207619tE c207619tE = new C207619tE();
        c207619tE.A03 = obj;
        c207619tE.A02 = i;
        c207619tE.A00 = i2;
        c207619tE.A01 = 33;
        c52052Sj.A00(c207619tE, new Object[0]);
        this.A00 = false;
    }

    @Override // p000X.EBO
    public void D5L(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        C169037vG.A0E(this.A0C, charSequence);
    }

    @Override // p000X.EBO
    public void D5M(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A00 = true;
        C169037vG.A0E(this.A0C, charSequence);
        this.A00 = false;
    }

    @Override // p000X.EBO
    public void D9b() {
        this.A0D.A00(new C80C(), new Object[0]);
    }

    @Override // p000X.EBO
    public void clearFocus() {
        this.A01.A00(new C170887yN(), new Object[0]);
    }

    @Override // p000X.EBO
    public int getSpanStart(Object obj) {
        C24750yX.A0G(obj, 0);
        C52052Sj c52052Sj = this.A04;
        C205459ot c205459ot = new C205459ot();
        c205459ot.A00 = obj;
        Number number = (Number) c52052Sj.A00(c205459ot, new Object[0]);
        if (number != null) {
            return number.intValue();
        }
        return -1;
    }

    @Override // p000X.EBO
    public CharSequence getText() {
        CharSequence charSequence = (CharSequence) this.A05.A00(new C167457sX(), new Object[0]);
        return charSequence == null ? "" : charSequence;
    }

    @Override // p000X.EBO
    public void removeSpan(Object obj) {
        C24750yX.A0G(obj, 0);
        this.A00 = true;
        C52052Sj c52052Sj = this.A07;
        C205469ou c205469ou = new C205469ou();
        c205469ou.A00 = obj;
        c52052Sj.A00(c205469ou, new Object[0]);
        this.A00 = false;
    }
}
