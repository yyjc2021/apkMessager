package p000X;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.note.models.MentionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* renamed from: X.3qZ */
/* loaded from: classes3.dex */
public final class C81603qZ {
    public final C273418w A00 = C273518x.A00(16445);

    /* JADX WARN: Removed duplicated region for block: B:65:0x004c A[EDGE_INSN: B:65:0x004c->B:55:0x004c BREAK  A[LOOP:1: B:45:0x002b->B:68:0x002b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x002b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MentionData A00(CharSequence charSequence, List list, int i, boolean z) {
        Object next;
        C18O.A1K(list, 0, charSequence);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            MentionData mentionData = (MentionData) obj;
            String str = mentionData.A03;
            int i2 = mentionData.A00;
            if (AbstractC18130li.A08(charSequence, str, i2, false) == i2) {
                arrayListA0t.add(obj);
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MentionData mentionData2 = (MentionData) next;
            int i3 = mentionData2.A00;
            if (z) {
                if (i >= i3) {
                    if (i >= i3 + mentionData2.A03.length()) {
                        break;
                    }
                } else {
                    continue;
                }
            } else if (i <= i3) {
                continue;
            } else if (i >= i3 + mentionData2.A03.length()) {
            }
        }
        return (MentionData) next;
    }

    public static final ArrayList A01(CharSequence charSequence, List list, int i) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((AbstractC187648sH) obj).A00.optInt("offset") + i < charSequence.length()) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = ((AbstractC187648sH) it.next()).A00;
            int iOptInt = jSONObject.optInt("offset") + i;
            arrayListA1R.add(new MentionData("", charSequence.subSequence(iOptInt, Math.min(jSONObject.optInt("length") + iOptInt, charSequence.length())).toString(), iOptInt));
        }
        return arrayListA1R;
    }

    public static final List A02(CharSequence charSequence, List list, int i, int i2) {
        List listA0s = AbstractC12100Xa.A0s(list, new C4NO(C24750yX.A0Q(0, list, charSequence) ? 1 : 0));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0s) {
            MentionData mentionData = (MentionData) obj;
            String str = mentionData.A03;
            int i3 = mentionData.A00;
            if (AbstractC18130li.A08(charSequence, str, i3, false) == i3) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj2 : arrayListA0t) {
            MentionData mentionData2 = (MentionData) obj2;
            int i4 = mentionData2.A00;
            if (i < mentionData2.A03.length() + i4 && i2 > i4) {
                arrayListA0t2.add(obj2);
            }
        }
        return arrayListA0t2;
    }

    public static final List A03(List list, int i, int i2) {
        C24750yX.A0G(list, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MentionData mentionData = (MentionData) it.next();
            int i3 = mentionData.A00;
            if (i3 >= i) {
                String str = mentionData.A04;
                String str2 = mentionData.A03;
                C18O.A1K(str, 0, str2);
                mentionData = new MentionData(str, str2, i3 + i2);
            }
            arrayListA1R.add(mentionData);
        }
        return arrayListA1R;
    }

    public final CharSequence A04(final FbUserSession fbUserSession, final CharSequence charSequence, final List list, final Function0 function0, final boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(list, 1);
        C24750yX.A0G(charSequence, 2);
        if (list.isEmpty() || charSequence.length() == 0) {
            return charSequence;
        }
        final SpannableString spannableString = new SpannableString(charSequence);
        C273418w.A0E(this.A00).execute(new Runnable() { // from class: X.65O
            public static final String __redex_internal_original_name = "MentionsUtils$getSpannedText$1";

            @Override // java.lang.Runnable
            public final void run() {
                List<NoteMentionEntry> list2 = list;
                CharSequence charSequence2 = charSequence;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (NoteMentionEntry noteMentionEntry : list2) {
                    long j = noteMentionEntry.A01;
                    if (j < charSequence2.length()) {
                        int i = (int) j;
                        arrayListA0t.add(new MentionData(String.valueOf(noteMentionEntry.A02), charSequence2.subSequence(i, Math.min((int) (j + noteMentionEntry.A00), charSequence2.length())).toString(), i));
                    }
                }
                this.A06(spannableString, fbUserSession, arrayListA0t, function0, z);
            }
        });
        return spannableString;
    }

    public final void A05(Spannable spannable, FbUserSession fbUserSession, List list) {
        Function0 function0;
        ArrayList arrayListA01;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, spannable);
        C07980Dd c07980DdA05 = new C03L("\u1f3b5 (.*)\\n(.*)\\n(.*)").A05(spannable);
        if (C09O.A00(c07980DdA05) <= 0 || ((C10610Qo) C09O.A01(c07980DdA05)).A01().size() != 4) {
            function0 = null;
            arrayListA01 = A01(spannable, list, 0);
        } else {
            List listA01 = ((C10610Qo) C09O.A01(c07980DdA05)).A01();
            String strA0w = C18N.A0w(listA01, zA0Q ? 1 : 0);
            String strA0w2 = C18N.A0w(listA01, 2);
            int length = strA0w.length() + 3 + 1;
            int length2 = strA0w2.length() + length + 1;
            arrayListA01 = A01(spannable, list, length2);
            ((InterfaceC77103i2) C272118f.A01(66287)).A7d(spannable, 30, 0, 2, zA0Q);
            spannable.setSpan(new C37174Hjs(), length, length2, 33);
            function0 = null;
        }
        A06(spannable, fbUserSession, arrayListA01, function0, false);
    }

    public final void A06(Spannable spannable, FbUserSession fbUserSession, List list, Function0 function0, boolean z) {
        Object c65s;
        C24750yX.A0G(list, 1);
        C24750yX.A0G(spannable, 2);
        Object[] spans = spannable.getSpans(0, spannable.length(), C65R.class);
        C24750yX.A0C(spans);
        for (Object obj : spans) {
            spannable.removeSpan(obj);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MentionData mentionData = (MentionData) it.next();
            int i = mentionData.A00;
            int iMin = Math.min(mentionData.A03.length() + i, spannable.length());
            String str = mentionData.A04;
            if (i < 0 || iMin > spannable.length() || i > iMin) {
                C18960nH.A0H(AbstractC36434HSp.A00(224), "Unable to set mention span", new IndexOutOfBoundsException());
            } else {
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                if (z) {
                    C24750yX.A0F(contextA00);
                    c65s = new C23038Avr(contextA00, fbUserSession, str, function0, new OMV(this));
                } else {
                    if (contextA00 == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    c65s = new C65S(contextA00);
                }
                spannable.setSpan(c65s, i, iMin, 33);
            }
        }
    }
}
