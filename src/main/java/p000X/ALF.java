package p000X;

import com.facebook.litho.LithoView;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public final class ALF implements InterfaceC22056Aes {
    public final /* synthetic */ A2C A00;

    public ALF(A2C a2c) {
        this.A00 = a2c;
    }

    @Override // p000X.InterfaceC22056Aes
    public void CNu(Reaction reaction) {
        int i;
        C24750yX.A0G(reaction, 0);
        A2C a2c = this.A00;
        BottomSheetBehavior bottomSheetBehavior = a2c.A0J;
        if (bottomSheetBehavior == null || bottomSheetBehavior.A0G != 2) {
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.A0B(4);
            }
            BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) AbstractC165627oS.A0x(), reaction.A01);
            if (!a2c.A0U) {
                a2c.A0F.CNu(reaction);
                if (basicEmojiA03 != null) {
                    a2c.A0C.A00(a2c.A03, basicEmojiA03);
                }
                BottomSheetBehavior bottomSheetBehavior2 = a2c.A0J;
                if (bottomSheetBehavior2 != null) {
                    bottomSheetBehavior2.A0B(5);
                    return;
                }
                return;
            }
            LithoView lithoView = a2c.A04;
            if (lithoView != null) {
                A2C.A00(lithoView, a2c, "", false);
            }
            if (a2c.A00 <= a2c.A0N.size()) {
                if (a2c.A06 == null || !C18N.A1X(C1CO.A03(), 72343402636912565L)) {
                    int size = a2c.A0N.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        if (reaction.equals(a2c.A0N.get(i2))) {
                            List list = a2c.A0N;
                            list.set(i2, list.get(a2c.A00));
                            break;
                        }
                        i2++;
                    }
                } else {
                    Set setA0x = AbstractC12100Xa.A0x(a2c.A0H.AjH());
                    boolean zContains = setA0x.contains(reaction);
                    boolean zContains2 = setA0x.contains(a2c.A0N.get(a2c.A00));
                    int iIndexOf = a2c.A0N.indexOf(reaction);
                    if (iIndexOf != -1) {
                        if (zContains2 == zContains) {
                            Object obj = a2c.A0N.get(a2c.A00);
                            List list2 = a2c.A0N;
                            list2.set(a2c.A00, list2.get(iIndexOf));
                            a2c.A0N.set(iIndexOf, obj);
                        }
                    } else if (zContains2 != zContains) {
                        int size2 = a2c.A0N.size();
                        if (zContains) {
                            int i3 = -1;
                            for (int i4 = 0; i4 < size2 && setA0x.contains(a2c.A0N.get(i4)); i4++) {
                                i3 = i4;
                            }
                            int i5 = i3 != -1 ? i3 + 1 : 0;
                            i = a2c.A00;
                            if (i5 != i) {
                                int i6 = i5 + 1;
                                if (i6 <= i) {
                                    while (true) {
                                        List list3 = a2c.A0N;
                                        list3.set(i, list3.get(i - 1));
                                        if (i == i6) {
                                            break;
                                        } else {
                                            i--;
                                        }
                                    }
                                }
                                a2c.A0N.set(i5, reaction);
                            } else {
                                a2c.A0N.set(i, reaction);
                            }
                        } else {
                            int i7 = -1;
                            for (int i8 = 0; i8 < size2 && setA0x.contains(a2c.A0N.get(i8)); i8++) {
                                i7 = i8;
                            }
                            int i9 = i7 != -1 ? i7 + 1 : 0;
                            int i10 = a2c.A00;
                            if (i9 > i10) {
                                i = i9 - 1;
                                while (i10 < i) {
                                    List list4 = a2c.A0N;
                                    int i11 = i10 + 1;
                                    list4.set(i10, list4.get(i11));
                                    i10 = i11;
                                }
                                a2c.A0N.set(i, reaction);
                            }
                        }
                    }
                    A2C.A01(a2c);
                }
                a2c.A0N.set(a2c.A00, reaction);
                A2C.A01(a2c);
            }
            if (basicEmojiA03 != null) {
                a2c.A0L.add(basicEmojiA03);
            }
            BottomSheetBehavior bottomSheetBehavior3 = a2c.A0J;
            if (bottomSheetBehavior3 != null) {
                bottomSheetBehavior3.A0B(4);
            }
        }
    }
}
