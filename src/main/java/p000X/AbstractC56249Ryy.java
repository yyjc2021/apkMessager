package p000X;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Ryy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56249Ryy extends AbstractC57295Ski {
    public final C4JT A00;
    public final ExecutorService A01;

    public AbstractC56249Ryy(C4JT c4jt, ExecutorService executorService) {
        C18P.A1I(c4jt, executorService);
        this.A00 = c4jt;
        this.A01 = executorService;
    }

    public abstract C84793wt A03(C57190SiM c57190SiM, ImmutableList immutableList);

    public abstract ImmutableList A04(InterfaceC39441nf interfaceC39441nf);

    public abstract ImmutableList A05(InterfaceC39441nf interfaceC39441nf);
}
