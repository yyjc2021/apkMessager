package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.8K4 */
/* loaded from: classes5.dex */
public final class C8K4 extends AbstractC90684La implements C4AN {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C273418w A08;
    public final AbstractC190198xY A09;
    public final C4I1 A0A;
    public final C4H8 A0B;
    public final List A0C;

    public C8K4(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        this.A06 = context;
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 65714);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A00 = C273518x.A00(32776);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66469);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66857);
        this.A0C = new ArrayList();
        this.A0B = new C187788sY(this, 7);
        this.A09 = new C1916391e(this, 5);
        this.A0A = new C191368zZ(this, 6);
    }

    private final InterfaceC22287Aj7 A00() {
        return (InterfaceC22287Aj7) this.A08.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C8K4 c8k4) {
        ImmutableList immutableListB9T;
        C8MA c8ma;
        String str;
        boolean z;
        Integer num;
        ImmutableList immutableList;
        c8k4.A04.A00.get();
        C0M4 c0m4 = c8k4.A03.A00;
        C8LM c8lm = ((C40531pn) ((C49W) c0m4.get())).A07;
        if (c8lm != null) {
            boolean z2 = false;
            boolean z3 = ((C8HQ) c8k4.A00()).A02 == 2;
            C8MC c8mcAkI = ((C49W) c0m4.get()).AkI();
            int i = ((C8HQ) c8k4.A00()).A02;
            if (i == 0) {
                immutableListB9T = ((C4FH) c8k4.A02.A00.get()).B9T();
            } else {
                if (i != 1) {
                    if (i != 2 && i == 3) {
                        immutableList = ((C8HQ) c8k4.A00()).A09;
                    }
                    immutableListB9T = ((C4FH) c8k4.A02.A00.get()).B9T();
                } else {
                    immutableList = ((C8HQ) c8k4.A00()).A0B;
                }
                if (immutableList.isEmpty()) {
                    immutableListB9T = ImmutableList.m410of();
                } else {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(c4ggA0e);
                        C4FH c4fh = (C4FH) C273418w.A0D(c8k4.A02);
                        C24750yX.A0F(strA0h);
                        C8MC c8mcB4a = c4fh.B4a(strA0h);
                        if (c8mcB4a != null) {
                            builder.add((Object) c8mcB4a);
                        }
                    }
                    immutableListB9T = builder.build();
                }
                C24750yX.A0C(immutableListB9T);
            }
            C06A c06a = new C06A(immutableListB9T.size());
            ArrayList arrayList = new ArrayList();
            C4GG it = immutableListB9T.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C8MC c8mc = (C8MC) it.next();
                if (c8mcAkI != null) {
                    z = Objects.equal(c8mc.A03.A03, c8mcAkI.A03.A03);
                }
                if (!z3 || z) {
                    C8MA c8ma2 = c8mc.A03;
                    String str2 = c8ma2.A04;
                    if (str2 != null && str2.length() != 0 && c8ma2.A08) {
                        int i2 = ((C8HQ) c8k4.A00()).A02;
                        if (i2 == 0) {
                            num = C0RG.A0C;
                            c06a.put(str2, num);
                            String str3 = c8ma2.A03;
                            C24750yX.A0C(str3);
                            arrayList.add(str3);
                        } else {
                            if (i2 == 1) {
                                num = C0RG.A01;
                            } else if (i2 != 2 || !z) {
                                num = C0RG.A00;
                            }
                            c06a.put(str2, num);
                            String str32 = c8ma2.A03;
                            C24750yX.A0C(str32);
                            arrayList.add(str32);
                        }
                    }
                }
            }
            if (((C8HQ) c8k4.A00()).A02 == 2 && c06a.size() > 8 && c8mcAkI != null && (c8ma = c8mcAkI.A03) != null && (str = c8ma.A04) != null && c06a.containsKey(str)) {
                c06a.clear();
                c06a.put(str, C0RG.A0C);
            }
            if (((C8HQ) c8k4.A00()).A02 == 2 || (((C8HQ) c8k4.A00()).A02 == 1 && ((C4FH) c8k4.A02.A00.get()).B9T().size() + 1 > ((C8HQ) c8k4.A00()).A0J)) {
                z2 = true;
            }
            C8LM.A00(c8lm, new C8L3(c8lm, c06a, z2));
            ((C8L5) c8k4.A05.A00.get()).A00(c06a.keySet());
            List list = c8k4.A0C;
            list.clear();
            list.addAll(c06a.keySet());
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CQa(Fragment fragment) {
        A01(this);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
        this.A04.A00.get();
        ((InterfaceC89804Gu) this.A02.A00.get()).A6Q(this.A0B);
        A00().A6N(this.A09);
        ((C8BY) this.A01.A00.get()).A0i(this.A0A, null);
        ((C4N0) this.A00.A00.get()).A03(this);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        ((InterfaceC89804Gu) C273418w.A0D(this.A02)).Coy(this.A0B);
        A00().Cow(this.A09);
        AbstractC165627oS.A0v(this.A01).A0h(this.A0A);
        ((C4N0) C273418w.A0D(this.A00)).A04(this);
        C8LM c8lm = AbstractC165637oT.A0m(this.A03).A07;
        if (c8lm != null) {
            C8LM.A00(c8lm, new C8L3(c8lm, new C06A(0), false));
            ((C8L5) C273418w.A0D(this.A05)).A00(C18170lm.A00);
        }
    }

    @Override // p000X.C4AN
    public Map Cih() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = this.A0C.iterator();
        while (it.hasNext()) {
            sbA0k.append(AnonymousClass001.A0h(it));
            sbA0k.append(',');
        }
        if (sbA0k.length() > 0) {
            sbA0k.deleteCharAt(sbA0k.length() - 1);
        }
        Map mapSingletonMap = Collections.singletonMap("Subscribed Streams", sbA0k.length() > 0 ? sbA0k.toString() : "None");
        C24750yX.A0C(mapSingletonMap);
        return mapSingletonMap;
    }
}
