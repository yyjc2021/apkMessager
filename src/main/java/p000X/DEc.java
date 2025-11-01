package p000X;

import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DEc implements TextWatcher {
    public Editable A00;
    public C27587Cy8 A01;
    public C03R A02;
    public C03R A03;
    public boolean A04;
    public boolean A06;
    public final LifecycleCoroutineScope A07;
    public final FbUserSession A08;
    public final C0K4 A0F;
    public final boolean A0G;
    public final C273418w A09 = C273518x.A00(66291);
    public final C273418w A0C = C273518x.A00(100429);
    public final C273418w A0B = C273318u.A00(16396);
    public final C273418w A0A = C273518x.A00(68417);
    public final List A0E = AnonymousClass001.A0t();
    public final List A0D = AnonymousClass001.A0t();
    public boolean A05 = true;

    public DEc(LifecycleCoroutineScope lifecycleCoroutineScope, FbUserSession fbUserSession, boolean z) {
        this.A08 = fbUserSession;
        this.A07 = lifecycleCoroutineScope;
        this.A0G = z;
        Integer numA10 = AbstractC93734aB.A10();
        this.A03 = new C03R(numA10, numA10);
        this.A0F = AnonymousClass016.A00(C0RG.A0C, new C22464Am4(this, 11));
    }

    public static final void A00(Editable editable, DEc dEc) {
        if (editable instanceof Spannable) {
            Object[] spans = editable.getSpans(0, editable.length(), C37187Hk5.class);
            C24750yX.A0C(spans);
            for (Object obj : spans) {
                editable.removeSpan(obj);
            }
            if (dEc.A05 && ((NotesAnimatedEmoji) C273418w.A0D(dEc.A0A)).A03(editable.toString())) {
                editable.setSpan(new C37187Hk5(), 0, editable.length(), 33);
                C27587Cy8 c27587Cy8 = dEc.A01;
                if (c27587Cy8 != null) {
                    NotesCreationFragment notesCreationFragment = c27587Cy8.A01;
                    int iA06 = AbstractC22358AkJ.A06(notesCreationFragment.A0L);
                    LithoView lithoView = notesCreationFragment.A07;
                    if (lithoView == null) {
                        AbstractC22352AkD.A12();
                        throw C0RU.createAndThrow();
                    }
                    C169037vG.A0B(lithoView.A0A, notesCreationFragment.A0T, iA06, iA06);
                }
            }
        }
    }

    public final void A01(List list) {
        List list2 = this.A0E;
        list2.clear();
        list2.addAll(list);
        this.A02 = null;
        C27587Cy8 c27587Cy8 = this.A01;
        if (c27587Cy8 != null) {
            c27587Cy8.A00();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        List list;
        C81603qZ c81603qZ;
        String str;
        C273418w.A0G(this.A09);
        FbUserSession fbUserSession = this.A08;
        A00(editable, this);
        this.A00 = editable;
        if (this.A0G && (editable instanceof Spannable) && !this.A06) {
            try {
                this.A06 = true;
                List list2 = this.A0D;
                if (list2.isEmpty()) {
                    c81603qZ = (C81603qZ) C273418w.A0D(this.A0C);
                    list = this.A0E;
                } else {
                    List listA0m = AbstractC12100Xa.A0m(list2);
                    list2.clear();
                    if (this.A04 && AbstractC22357AkI.A04(this.A03) == AbstractC22356AkH.A04(this.A03)) {
                        List listA00 = C22559Ane.A00(listA0m, 19);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj : listA00) {
                            C03R c03r = (C03R) obj;
                            MentionData mentionData = (MentionData) c03r.first;
                            MentionData mentionData2 = (MentionData) c03r.second;
                            AbstractC22358AkJ.A1V(mentionData.A03, mentionData2 != null ? mentionData2.A03 : null, obj, arrayListA0t);
                        }
                        Iterator it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            C03R c03rA12 = AbstractC22353AkE.A12(it);
                            MentionData mentionData3 = (MentionData) c03rA12.first;
                            MentionData mentionData4 = (MentionData) c03rA12.second;
                            int i = mentionData3.A00;
                            int iMin = Math.min((mentionData3.A03.length() + i) - 1, editable.length());
                            if (mentionData4 == null || (str = mentionData4.A03) == null) {
                                str = "";
                            }
                            editable.replace(i, iMin, str);
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it2 = listA0m.iterator();
                    while (it2.hasNext()) {
                        Object obj2 = AbstractC22353AkE.A12(it2).second;
                        if (obj2 != null) {
                            arrayListA0t2.add(obj2);
                        }
                    }
                    list = this.A0E;
                    list.clear();
                    list.addAll(arrayListA0t2);
                    C27587Cy8 c27587Cy8 = this.A01;
                    if (c27587Cy8 != null) {
                        NotesCreationFragment notesCreationFragment = c27587Cy8.A01;
                        NotesMentionsController notesMentionsController = notesCreationFragment.A0B;
                        if (notesMentionsController == null) {
                            C24750yX.A0O("mentionsController");
                            throw C0RU.createAndThrow();
                        }
                        List list3 = notesMentionsController.A03;
                        list3.clear();
                        list3.addAll(arrayListA0t2);
                        List list4 = ((DEU) notesCreationFragment.A0e.getValue()).A00;
                        list4.clear();
                        list4.addAll(arrayListA0t2);
                    }
                    c81603qZ = (C81603qZ) C273418w.A0D(this.A0C);
                    C24750yX.A0K(editable, "null cannot be cast to non-null type android.text.Spannable");
                }
                c81603qZ.A06(editable, fbUserSession, list, null, false);
            } finally {
                this.A06 = false;
                this.A00 = editable;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x00f6, code lost:
    
        r1 = r16.size();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ArrayList arrayListA1S;
        int length;
        ?? A1S;
        int i4;
        ((AbstractC152337Aq) C273418w.A0D(this.A09)).beforeTextChanged(charSequence, i, i2, i3);
        if (this.A0G && (charSequence instanceof Spannable)) {
            this.A04 = AbstractC22357AkI.A1W(i3, i2);
            List list = this.A0D;
            list.clear();
            MentionData mentionData = null;
            if (AbstractC93754aD.A1U(AbstractC22357AkI.A04(this.A03), AbstractC22356AkH.A04(this.A03))) {
                C273418w.A0D(this.A0C);
                List list2 = this.A0E;
                List listA03 = C81603qZ.A03(list2, i, i3 - i2);
                C273418w.A0D(this.A0C);
                List listA02 = C81603qZ.A02(charSequence, list2, AbstractC22357AkI.A04(this.A03), AbstractC22356AkH.A04(this.A03));
                ArrayList arrayListA0d = AbstractC12100Xa.A0d(list2, listA03);
                arrayListA1S = AnonymousClass177.A1S(arrayListA0d);
                Iterator it = arrayListA0d.iterator();
                while (it.hasNext()) {
                    C03R c03rA12 = AbstractC22353AkE.A12(it);
                    Object obj = c03rA12.first;
                    arrayListA1S.add(listA02.contains(obj) ? C18N.A17(obj, null) : C18N.A17(obj, c03rA12.second));
                }
            } else {
                C273418w.A0D(this.A0C);
                List<MentionData> list3 = this.A0E;
                MentionData mentionDataA00 = C81603qZ.A00(charSequence, list3, i, i3 < i2);
                if (mentionDataA00 == null) {
                    C273418w.A0D(this.A0C);
                    A1S = C81603qZ.A03(list3, i, i3 - i2);
                } else {
                    boolean z = this.A04;
                    C273418w c273418w = this.A0C;
                    if (z) {
                        C273418w.A0D(c273418w);
                        String str = mentionDataA00.A03;
                        ArrayList arrayListA0g = AbstractC12100Xa.A0g(C18O.A0w(str, " ", 0));
                        if (arrayListA0g.size() == 1 || i == (i4 = mentionDataA00.A00)) {
                            length = -str.length();
                        } else {
                            List listA032 = C09O.A03(C09O.A0A(C29920E1n.A00, AbstractC22352AkD.A0y(" ").A05(str)));
                            Iterator it2 = listA032.iterator();
                            int size = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                if (i < C18P.A08(it2) + i4) {
                                    if (size == -1) {
                                        break;
                                    }
                                } else {
                                    size++;
                                }
                            }
                            arrayListA0g.remove(size);
                            if (size == 0) {
                                arrayListA0g.set(0, AbstractC10760Rg.A0N((String) arrayListA0g.get(0), '@'));
                            }
                            String strA0b = AbstractC12100Xa.A0b(" ", "", "", arrayListA0g, null, -1);
                            String str2 = mentionDataA00.A04;
                            C24750yX.A0G(str2, 0);
                            C24750yX.A0G(strA0b, 1);
                            mentionData = new MentionData(str2, strA0b, i4);
                            length = mentionData.A03.length() - str.length();
                        }
                        C273418w.A0D(this.A0C);
                        int i5 = mentionDataA00.A00;
                        C24750yX.A0G(list3, 0);
                        A1S = AnonymousClass177.A1S(list3);
                        for (MentionData mentionData2 : list3) {
                            int i6 = mentionData2.A00;
                            if (i6 == i5) {
                                mentionData2 = mentionData;
                            } else if (i6 >= i5) {
                                String str3 = mentionData2.A04;
                                String str4 = mentionData2.A03;
                                C24750yX.A0G(str3, 0);
                                C24750yX.A0G(str4, 1);
                                mentionData2 = new MentionData(str3, str4, i6 + length);
                            }
                            A1S.add(mentionData2);
                        }
                    } else {
                        C273418w.A0D(c273418w);
                        ArrayList arrayListA0d2 = AbstractC12100Xa.A0d(list3, C81603qZ.A03(list3, i, i3 - i2));
                        arrayListA1S = AnonymousClass177.A1S(arrayListA0d2);
                        Iterator it3 = arrayListA0d2.iterator();
                        while (it3.hasNext()) {
                            C03R c03rA122 = AbstractC22353AkE.A12(it3);
                            Object obj2 = c03rA122.first;
                            arrayListA1S.add(C24750yX.areEqual(obj2, mentionDataA00) ? C18N.A17(obj2, null) : C18N.A17(obj2, c03rA122.second));
                        }
                    }
                }
                arrayListA1S = AbstractC12100Xa.A0d(list3, A1S);
            }
            list.addAll(arrayListA1S);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C27587Cy8 c27587Cy8;
        C24750yX.A0G(charSequence, 0);
        ((AbstractC152337Aq) C273418w.A0D(this.A09)).onTextChanged(charSequence, i, i2, i3);
        if (this.A0G && (charSequence instanceof Spannable)) {
            int i4 = i3 - i2;
            if (i4 > 0 && charSequence.charAt(i) == '@' && (i == 0 || C05B.A00(charSequence.charAt(i - 1)))) {
                int i5 = i4 + i;
                int length = charSequence.length();
                if (i5 > length) {
                    i5 = length;
                }
                this.A02 = C18O.A0y(Integer.valueOf(i), i5);
                C27587Cy8 c27587Cy82 = this.A01;
                if (c27587Cy82 != null) {
                    c27587Cy82.A01(i, AbstractC22356AkH.A0u(charSequence, i, i5));
                    return;
                }
                return;
            }
            C03R c03r = this.A02;
            if (c03r != null) {
                int iA04 = AbstractC22357AkI.A04(c03r);
                int iA042 = AbstractC22356AkH.A04(c03r);
                C03R c03rA0y = null;
                if (iA04 + 1 <= i && i <= iA042) {
                    Integer numValueOf = Integer.valueOf(iA04);
                    int i6 = iA042 + i4;
                    int length2 = charSequence.length();
                    if (i6 > length2) {
                        i6 = length2;
                    }
                    c03rA0y = C18O.A0y(numValueOf, i6);
                }
                this.A02 = c03rA0y;
                if (c03rA0y != null && (c27587Cy8 = this.A01) != null) {
                    c27587Cy8.A01(AbstractC22357AkI.A04(c03rA0y), AbstractC22356AkH.A0u(charSequence, AbstractC22357AkI.A04(c03rA0y), AbstractC22356AkH.A04(c03rA0y)));
                    return;
                }
                C27587Cy8 c27587Cy83 = this.A01;
                if (c27587Cy83 != null) {
                    c27587Cy83.A00();
                }
            }
        }
    }
}
