package p000X;

/* renamed from: X.7Sv, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7Sv {
    public void A00(InterfaceC165557oC interfaceC165557oC) {
        if (this instanceof C102124pm) {
            interfaceC165557oC.ABP();
            try {
                interfaceC165557oC.ASS(AbstractC10760Rg.A0X("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ", System.currentTimeMillis() - AbstractC103154rx.A00, " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))"));
                interfaceC165557oC.D5i();
            } finally {
                interfaceC165557oC.ARY();
            }
        }
    }
}
