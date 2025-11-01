package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.9gQ */
/* loaded from: classes5.dex */
public final class C201119gQ {
    public Context A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:126:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence A00(C181488gO c181488gO) throws Resources.NotFoundException {
        C21669AVp c21669AVp;
        AO5 ao5;
        ImmutableList immutableListA07;
        ImmutableList immutableListA072;
        String strA02;
        Context context;
        int i;
        String string;
        Context context2;
        int i2;
        C24750yX.A0G(c181488gO, 0);
        Message message = c181488gO.A03;
        if (C4IA.A03(message)) {
            String strA0l = AbstractC93744aC.A0l(this.A00.getResources(), C2VJ.A01((C2VJ) C273418w.A0D(this.A02), message.A06, true), 2132021542);
            C24750yX.A0C(strA0l);
            return strA0l;
        }
        A15 a15 = (A15) C273418w.A0D(this.A01);
        String strA01 = c181488gO.A04.A01("seenCountsV2", "");
        if (strA01.length() > 0) {
            C53222Yx c53222Yx = (C53222Yx) C272118f.A01(68618);
            C1BN.A0A();
            if (!C2TH.A07(c181488gO.A05) || !c181488gO.A0Z) {
                return strA01;
            }
            if (!C18N.A1V(C1DO.A0A, C53222Yx.A00(c53222Yx), 36318990783298356L)) {
                return strA01;
            }
        }
        C8YD c8yd = c181488gO.A07;
        if (c8yd != null && c181488gO.A0U) {
            switch (c8yd.ordinal()) {
                case 0:
                    return ((C79963nX) C273418w.A0D(a15.A03)).A02();
                case 1:
                case 3:
                    FbUserSession fbUserSession = C19p.A07;
                    AbstractC93754aD.A1E(a15.A04);
                    return ((C79963nX) C273418w.A0D(a15.A03)).A03(message.A04);
                case 2:
                    return ((C79963nX) C273418w.A0D(a15.A03)).A01(AbstractC93754aD.A0M(a15.A00), c181488gO);
                case 4:
                case 6:
                    FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(a15.A00);
                    ThreadKey threadKey = message.A0V;
                    if (ThreadKey.A0q(threadKey)) {
                        C79963nX c79963nX = (C79963nX) C273418w.A0D(a15.A03);
                        C79963nX.A00(c79963nX);
                        if (c181488gO.A0a) {
                            List list = c181488gO.A0S;
                            C24750yX.A0B(list);
                            if (!list.isEmpty()) {
                                long j = ((ThreadParticipant) list.get(0)).A02;
                                if (j > 0) {
                                    long jA00 = C273418w.A00(c79963nX.A01) - j;
                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                    long minutes = timeUnit.toMinutes(jA00);
                                    if (minutes > 0) {
                                        if (minutes < 60) {
                                            context2 = c79963nX.A00;
                                            i2 = 2132025768;
                                        } else {
                                            minutes = timeUnit.toHours(jA00);
                                            if (minutes < 24) {
                                                context2 = c79963nX.A00;
                                                i2 = 2132025767;
                                            } else {
                                                minutes = timeUnit.toDays(jA00);
                                                context2 = c79963nX.A00;
                                                i2 = 2132025766;
                                            }
                                        }
                                        string = C18O.A0f(context2, Long.valueOf(minutes), i2);
                                    } else {
                                        string = c79963nX.A00.getString(2132025762);
                                    }
                                }
                            }
                        }
                        C24750yX.A0F(string);
                        return string;
                    }
                    C24750yX.A0G(fbUserSessionA0M, 1);
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSessionA0M, 16671);
                    List list2 = c181488gO.A0S;
                    C24750yX.A0B(list2);
                    synchronized (list2) {
                        c21669AVp = A15.A05;
                        C0VB.A02(list2, c21669AVp);
                        C36611i3 c36611i3 = (C36611i3) c29931LmA0L.get();
                        ao5 = A15.A06;
                        immutableListA07 = c36611i3.A07(threadKey, AbstractC29301Ir.A04(ao5, list2));
                    }
                    if (immutableListA07.isEmpty()) {
                        return ((C79963nX) C273418w.A0D(a15.A03)).A01(fbUserSessionA0M, c181488gO);
                    }
                    List list3 = c181488gO.A0T;
                    C24750yX.A0B(list3);
                    synchronized (list3) {
                        C0VB.A02(list3, c21669AVp);
                        immutableListA072 = ((C36611i3) c29931LmA0L.get()).A07(threadKey, AbstractC29301Ir.A04(ao5, list3));
                    }
                    if (immutableListA072.isEmpty()) {
                        C79963nX c79963nX2 = (C79963nX) C273418w.A0D(a15.A03);
                        C79963nX.A00(c79963nX2);
                        String string2 = c79963nX2.A00.getString(2132025763);
                        C24750yX.A0F(string2);
                        return string2;
                    }
                    int size = immutableListA07.size();
                    int size2 = immutableListA072.size();
                    if (size + size2 <= 15 || size2 > 3) {
                        C79963nX c79963nX3 = (C79963nX) C273418w.A0D(a15.A03);
                        strA02 = ((C53762aQ) C273418w.A0D(c79963nX3.A02)).A02(immutableListA07);
                        C79963nX.A00(c79963nX3);
                        context = c79963nX3.A00;
                        i = 2132025765;
                    } else {
                        C79963nX c79963nX4 = (C79963nX) C273418w.A0D(a15.A03);
                        strA02 = ((C53762aQ) C273418w.A0D(c79963nX4.A02)).A02(immutableListA072);
                        C79963nX.A00(c79963nX4);
                        context = c79963nX4.A00;
                        i = 2132025764;
                    }
                    String strA0f = C18O.A0f(context, strA02, i);
                    C24750yX.A0F(strA0f);
                    return AbstractC165627oS.A0y(a15.A01).BjF(a15.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900af), strA0f);
                case 7:
                    return AbstractC93744aC.A0k(a15.A00.getResources(), 2132025776);
            }
        }
        return ((C2VJ) C273418w.A0D(a15.A02)).A04(message.A05);
    }
}
