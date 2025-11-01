package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: X.7eN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159787eN implements InterfaceC163237k7 {
    public static final C159787eN A00 = new C159787eN();

    public static final boolean A00(InterfaceC164647mX interfaceC164647mX) {
        C5WZ c5wz;
        Photo photoA08;
        C186378pt c186378pt;
        return (interfaceC164647mX instanceof C5WZ) && ((photoA08 = (c5wz = (C5WZ) interfaceC164647mX).A08()) == null || !photoA08.A0K) && (c186378pt = (C186378pt) c5wz.B09(C130806Dk.A00)) != null && c186378pt.A00 > 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163237k7
    public ImmutableList Ciy(ImmutableList immutableList) {
        boolean zAreEqual;
        String str;
        C24750yX.A0G(immutableList, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableList immutableListA00 = AbstractC07670Bu.A00(AbstractC12100Xa.A0k(immutableList));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap mapA0w = AnonymousClass001.A0w();
        int size = immutableListA00.size();
        for (int i = 0; i < size; i++) {
            if (!linkedHashSet.contains(Integer.valueOf(i))) {
                boolean zA00 = A00((InterfaceC164647mX) AbstractC93744aC.A0g(immutableListA00, i));
                E e = immutableListA00.get(i);
                if (zA00) {
                    C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.photo.PhotoMessage");
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) e;
                    C130806Dk c130806Dk = C130806Dk.A00;
                    InterfaceC118405he interfaceC118405heB09 = abstractC187088rA.B09(c130806Dk);
                    if (interfaceC118405heB09 == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    C186378pt c186378pt = (C186378pt) interfaceC118405heB09;
                    String str2 = c186378pt.A01;
                    int i2 = c186378pt.A00;
                    if (i2 <= 1) {
                        throw AbstractC93744aC.A0V();
                    }
                    mapA0w.putIfAbsent(str2, Integer.valueOf(arrayListA0t.size()));
                    ArrayList arrayListA1E = AbstractC16250gj.A1E((C5WZ) abstractC187088rA);
                    int size2 = immutableListA00.size();
                    for (int i3 = i + 1; i3 < size2; i3++) {
                        if (!linkedHashSet.contains(Integer.valueOf(i3))) {
                            if (arrayListA1E.size() >= i2) {
                                break;
                            }
                            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) AbstractC93744aC.A0g(immutableListA00, i3);
                            if (interfaceC164647mX instanceof C5WZ) {
                                C186378pt c186378pt2 = (C186378pt) ((AbstractC187088rA) interfaceC164647mX).B09(c130806Dk);
                                zAreEqual = C24750yX.areEqual(c186378pt2 != null ? c186378pt2.A01 : null, str2);
                            } else {
                                zAreEqual = false;
                            }
                            E e2 = immutableListA00.get(i3);
                            if (zAreEqual) {
                                C24750yX.A0K(e2, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.photo.PhotoMessage");
                                arrayListA1E.add(e2);
                            } else {
                                C24750yX.A0C(e2);
                                if (A00((InterfaceC164647mX) e2)) {
                                    C186378pt c186378pt3 = (C186378pt) ((InterfaceC164647mX) immutableListA00.get(i3)).B09(c130806Dk);
                                    if (c186378pt3 == null || (str = c186378pt3.A01) == null) {
                                        throw AnonymousClass001.A0L("Required value was null.");
                                    }
                                    mapA0w.putIfAbsent(str, Integer.valueOf(arrayListA0t.size() + mapA0w.size()));
                                } else {
                                    arrayListA0t.add(AbstractC93744aC.A0g(immutableListA00, i3));
                                }
                            }
                            linkedHashSet.add(Integer.valueOf(i3));
                        }
                    }
                    Object objRemove = mapA0w.remove(str2);
                    if (objRemove == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    int iA01 = AnonymousClass001.A01(objRemove);
                    if (arrayListA1E.size() > 1) {
                        String str3 = ((AbstractC187088rA) AbstractC12100Xa.A0U(arrayListA1E)).A08;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA1E);
                        Iterator it = arrayListA1E.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(((AbstractC187088rA) it.next()).A08);
                        }
                        ImmutableList.Builder builder = ImmutableList.builder();
                        Iterator it2 = arrayListA1E.iterator();
                        while (it2.hasNext()) {
                            C79J c79jA07 = ((C79K) it2.next()).A07();
                            c79jA07.A00 = str3;
                            c79jA07.A01 = arrayListA1R;
                            C79K c79kA05 = c79jA07.A05();
                            C24750yX.A0K(c79kA05, "null cannot be cast to non-null type T of com.facebook.xapp.messaging.threadview.model.message.AbstractSubMessage");
                            builder.add((Object) c79kA05);
                        }
                        ImmutableList immutableListA01 = C1C4.A01(builder);
                        Object objA0U = AbstractC12100Xa.A0U(immutableListA01);
                        C24750yX.A0C(objA0U);
                        AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) objA0U;
                        C24750yX.A0G(abstractC187088rA2, 0);
                        C7M6 c7m6 = new C7M6(abstractC187088rA2);
                        ((C7MB) c7m6).A00 = C18N.A0c();
                        c7m6.A06(immutableListA01);
                        ((C7MB) c7m6).A00 = immutableListA01;
                        arrayListA0t.add(iA01, c7m6.A00());
                    } else {
                        arrayListA0t.add(iA01, abstractC187088rA);
                    }
                } else {
                    C24750yX.A0C(e);
                    arrayListA0t.add(e);
                }
            }
        }
        return arrayListA0t.size() == immutableList.size() ? immutableList : AbstractC07670Bu.A00(AbstractC12100Xa.A0k(arrayListA0t));
    }
}
