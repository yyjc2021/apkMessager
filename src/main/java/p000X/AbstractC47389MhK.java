package p000X;

import com.facebook.tagging.model.TaggingProfile;
import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.MhK */
/* loaded from: classes9.dex */
public abstract class AbstractC47389MhK {
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    public static final boolean A00(TaggingProfile taggingProfile, String str, int i, int i2, boolean z) {
        int length;
        ?? A0Q = C24750yX.A0Q(0, taggingProfile, str);
        if (str.length() != 0) {
            Name name = taggingProfile.A05;
            if (name != null && name.A00().length() != 0) {
                ArrayList arrayListA15 = ECG.A15(str);
                for (int i3 = r3 - (A0Q == true ? 1 : 0); -1 < i3; i3--) {
                    if (str.codePointAt(i3) == 32) {
                        String strA18 = AbstractC93734aB.A18(str, i3 + 1);
                        if (strA18.length() > 0) {
                            arrayListA15.add(strA18);
                        }
                    }
                }
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList immutableList = taggingProfile.A06;
                if (!immutableList.isEmpty()) {
                    String[] strArrA1b = C18N.A1b(immutableList, 0);
                    Collections.addAll(hashSetA0x, Arrays.copyOf(strArrA1b, strArrA1b.length));
                }
                Name name2 = taggingProfile.A05;
                String strA00 = name2.A00();
                C24750yX.A0C(strA00);
                String[] strArrA1M = AbstractC93764aE.A1M(AbstractC76803hP.A0I(strA00), " ", 0);
                Collections.addAll(hashSetA0x, Arrays.copyOf(strArrA1M, strArrA1M.length));
                String strA002 = name2.A00();
                C24750yX.A0C(strA002);
                hashSetA0x.add(AbstractC76803hP.A0I(strA002));
                String str2 = taggingProfile.A0I;
                if (str2 != null && str2.length() > 0) {
                    hashSetA0x.add(AbstractC76803hP.A0I(str2));
                }
                String str3 = taggingProfile.A07;
                if (str3 != null && str3.length() != 0) {
                    hashSetA0x.add(AbstractC76803hP.A0I(str3));
                }
                Iterator it = arrayListA15.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    if (z) {
                        if (strA0h != null && (length = strA0h.length()) >= A0Q) {
                            int i4 = i2;
                            if (Character.isUpperCase(strA0h.charAt(0))) {
                                i4 = i;
                            }
                            if (length < i4) {
                                continue;
                            }
                        }
                    }
                    String[] strArrA1b2 = AbstractC44811L6q.A1b(hashSetA0x, 0);
                    String strA0I = AbstractC76803hP.A0I(strA0h);
                    for (String str4 : strArrA1b2) {
                        C24750yX.A0G(str4, 0);
                        if (!str4.startsWith(strA0I)) {
                            int iA03 = AbstractC44810L6p.A03(strA0I, A0Q == true ? 1 : 0);
                            int i5 = 0;
                            boolean z2 = false;
                            while (i5 <= iA03) {
                                int i6 = iA03;
                                if (!z2) {
                                    i6 = i5;
                                }
                                boolean zA1K = AbstractC93764aE.A1K(strA0I, i6);
                                if (z2) {
                                    if (!zA1K) {
                                        break;
                                    }
                                    iA03--;
                                } else if (zA1K) {
                                    i5++;
                                } else {
                                    z2 = true;
                                }
                            }
                            if (!str4.equals(AbstractC93754aD.A0o(iA03, i5, strA0I))) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return A0Q;
    }
}
