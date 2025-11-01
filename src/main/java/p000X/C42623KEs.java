package p000X;

import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.KEs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42623KEs implements OWY {
    @Override // p000X.OWY
    public boolean ASC(String str) {
        C24750yX.A0G(str, 0);
        Pattern pattern = JK8.A05;
        boolean zA1V = false;
        int length = str.length();
        if (length != 0 && str.codePointCount(0, length - 1) <= 10) {
            zA1V = C18O.A1V(str, (Pattern) C18N.A0q(JK8.A04));
        }
        return !zA1V;
    }

    @Override // p000X.OWY
    public boolean ASF(List list) {
        int length;
        C24750yX.A0G(list, 0);
        if (list.size() > 1) {
            return true;
        }
        String str = (String) AbstractC12100Xa.A0W(list);
        Pattern pattern = JK8.A05;
        boolean zA1V = false;
        if (str != null && (length = str.length()) != 0 && str.codePointCount(0, length - 1) <= 10) {
            zA1V = C18O.A1V(str, (Pattern) C18N.A0q(JK8.A04));
        }
        return !zA1V;
    }
}
