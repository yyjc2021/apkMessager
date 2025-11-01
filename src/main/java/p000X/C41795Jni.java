package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.Jni */
/* loaded from: classes8.dex */
public final class C41795Jni {
    public J5R A00;
    public JRA A01;
    public final int A02;
    public final String A03;
    public final List A04;
    public final Map A05;

    public C41795Jni() {
        this("", AnonymousClass001.A0t(), C18N.A10(), null, null, 0);
    }

    public final void A00(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A05.put(str, str2);
    }

    public final void A01(C41795Jni c41795Jni) {
        C24750yX.A0G(c41795Jni, 0);
        this.A04.add(c41795Jni);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41795Jni) {
                C41795Jni c41795Jni = (C41795Jni) obj;
                if (this.A02 != c41795Jni.A02 || !C24750yX.areEqual(this.A03, c41795Jni.A03) || !C24750yX.areEqual(this.A05, c41795Jni.A05) || !C24750yX.areEqual(this.A04, c41795Jni.A04) || !C24750yX.areEqual(this.A01, c41795Jni.A01) || !C24750yX.areEqual(this.A00, c41795Jni.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC36435HSq.A0C(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A05, AnonymousClass001.A04(this.A03, this.A02 * 31))) * 31, AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DataItem(id=");
        sbA0k.append(this.A02);
        sbA0k.append(", title=");
        sbA0k.append(this.A03);
        sbA0k.append(", data=");
        sbA0k.append(this.A05);
        sbA0k.append(", childItems=");
        sbA0k.append(this.A04);
        AbstractC36440HSv.A1R(sbA0k, ", toggleConfig=");
        sbA0k.append(", buttonConfig=");
        sbA0k.append(this.A01);
        sbA0k.append(", textInputConfig=");
        sbA0k.append((Object) null);
        sbA0k.append(", dropdownMenuConfig=");
        sbA0k.append((Object) null);
        sbA0k.append(", autoCompleteTextViewConfig=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C41795Jni(String str, List list, Map map, J5R j5r, JRA jra, int i) {
        C24750yX.A0G(str, 2);
        this.A02 = i;
        this.A03 = str;
        this.A05 = map;
        this.A04 = list;
        this.A01 = jra;
        this.A00 = j5r;
    }
}
