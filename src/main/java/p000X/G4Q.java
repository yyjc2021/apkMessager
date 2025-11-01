package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G4Q {
    public static final G4Q A05;
    public ThreadSummary A00;
    public MigColorScheme A01;
    public ImmutableList A02;
    public Integer A03;
    public Integer A04;

    static {
        Integer num = C0RG.A00;
        ImmutableList immutableListA0c = C18N.A0c();
        C24750yX.A0G(num, 1);
        G4Q g4q = new G4Q();
        g4q.A04 = num;
        g4q.A00 = null;
        g4q.A03 = null;
        g4q.A01 = null;
        g4q.A02 = immutableListA0c;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = g4q;
    }
}
