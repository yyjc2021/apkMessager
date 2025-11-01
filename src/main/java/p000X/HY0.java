package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class HY0 {
    public static final HY4 A0C = new HY4();
    public static volatile HY0 A0D;
    public final Context A00;
    public final C44890LAj A01;
    public final AbstractC36658Hb7 A02;
    public final C22681Aph A03;
    public final AbstractC40251J6o A04;
    public final JG8 A05;
    public final HXX A06;
    public final C36543HXw A07;
    public final JGD A08;
    public final C36545HXy A09;
    public final HXX A0A;
    public final HXX A0B;

    public HY0(Context context, C44890LAj c44890LAj, AbstractC36658Hb7 abstractC36658Hb7, C22681Aph c22681Aph, AbstractC40251J6o abstractC40251J6o, C36545HXy c36545HXy, JG8 jg8, InterfaceC44374Kvc interfaceC44374Kvc, InterfaceC44374Kvc interfaceC44374Kvc2, InterfaceC44374Kvc interfaceC44374Kvc3, C36543HXw c36543HXw, JGD jgd) {
        this.A00 = context;
        this.A05 = jg8;
        this.A08 = jgd;
        this.A03 = c22681Aph;
        this.A02 = abstractC36658Hb7;
        this.A07 = c36543HXw;
        this.A04 = abstractC40251J6o;
        this.A09 = c36545HXy;
        this.A01 = c44890LAj;
        this.A0A = new HXX(interfaceC44374Kvc);
        this.A06 = new HXX(interfaceC44374Kvc2);
        this.A0B = new HXX(interfaceC44374Kvc3);
    }

    public static HY0 A00() {
        if (A0D == null) {
            synchronized (HY0.class) {
                if (A0D == null) {
                    throw AnonymousClass001.A0P("Can't find bloks instance. Is it initialized?");
                }
            }
        }
        return A0D;
    }

    public LG2 A01() {
        return (LG2) this.A0A.A00();
    }
}
