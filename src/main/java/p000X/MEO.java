package p000X;

/* loaded from: classes9.dex */
public final class MEO extends OGO {
    public static final String __redex_internal_original_name = "PreAndPostExecutionWrappedIgRunnable";
    public final OGO A00;

    public MEO(OGO ogo) {
        super(ogo.A01, ogo.A00, ogo.A03, ogo.A02);
        this.A00 = ogo;
    }

    public boolean equals(Object obj) {
        MEO meo;
        OGO ogo = this.A00;
        OGO ogo2 = null;
        if ((obj instanceof MEO) && (meo = (MEO) obj) != null) {
            ogo2 = meo.A00;
        }
        return C24750yX.areEqual(ogo, ogo2);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (Thread.interrupted()) {
            Object obj = AbstractC47545MkB.A00.get();
            NjU.A01.DBI("IgExecutor-Leaked-Interrupted-State-Pre-Execution", obj == null ? "Unable to find runnable id." : String.valueOf(obj));
        }
        OGO ogo = this.A00;
        ogo.run();
        int i = ogo.A01;
        try {
            if (Thread.interrupted()) {
                NjU.A01.DBI("IgExecutor-Leaked-Interrupted-State-POST-Execution", String.valueOf(i));
            }
        } finally {
            AbstractC47545MkB.A00.set(Integer.valueOf(i));
        }
    }

    public String toString() {
        return this.A00.toString();
    }
}
