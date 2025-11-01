package p000X;

import com.facebook.common.mindeputils.IVerboseDebuggable;

/* renamed from: X.0fT */
/* loaded from: classes.dex */
public final class EnumC15550fT extends Enum implements IVerboseDebuggable {
    public static int A00 = -1;
    public static final C09990Nr A01;
    public static final /* synthetic */ EnumC15550fT[] A02;
    public static final EnumC15550fT A03;
    public static final EnumC15550fT A04;
    public static final EnumC15550fT A05;
    public static final EnumC15550fT A06;
    public static final EnumC15550fT A07;
    public static final EnumC15550fT A08;
    public static final EnumC15550fT A09;
    public static final EnumC15550fT A0A;
    public static final EnumC15550fT A0B;
    public final C15920gA activityThreadHandlerWhatCodes;
    public final C15680fj appThreadBinderCodes;
    public final String friendlyName;
    public final EnumC15660fh lifecycleState;

    static {
        EnumC15550fT enumC15550fT = new EnumC15550fT(EnumC15660fh.A0E, "PRE_ON_CREATE", "before on create", 0);
        A0A = enumC15550fT;
        EnumC15550fT enumC15550fT2 = new EnumC15550fT(EnumC15660fh.A07, "ON_CREATE", "on create", 1);
        A03 = enumC15550fT2;
        EnumC15550fT enumC15550fT3 = new EnumC15550fT(EnumC15660fh.A0C, "ON_START", "on start", 2);
        A08 = enumC15550fT3;
        EnumC15660fh enumC15660fh = EnumC15660fh.A0B;
        C15900g8 c15900g8 = C15900g8.A00;
        C15920gA c15920gA = new C15920gA("what", c15900g8, new C15900g8("What", 107, "RESUME_ACTIVITY", null, false));
        C15670fi c15670fi = C15670fi.A02;
        EnumC15550fT enumC15550fT4 = new EnumC15550fT(enumC15660fh, new C15680fj("binder", c15670fi, new C15670fi("Binder", 5, "SCHEDULE_RESUME_ACTIVITY_TRANSACTION", null, false), new C15670fi("Binder", -19842, "TRANSACTION_scheduleResumeActivity", null, false)), c15920gA, "ON_RESUME", "on resume", 3);
        A07 = enumC15550fT4;
        EnumC15550fT enumC15550fT5 = new EnumC15550fT(EnumC15660fh.A09, new C15680fj("binder", c15670fi, new C15670fi("Binder", 1, "SCHEDULE_PAUSE_ACTIVITY_TRANSACTION", null, false), new C15670fi("Binder", 1, "TRANSACTION_schedulePauseActivity", null, false)), new C15920gA("what", c15900g8, new C15900g8("What", 101, "PAUSE_ACTIVITY", null, false), new C15900g8("What", 102, "PAUSE_ACTIVITY_FINISHING", null, false)), "ON_PAUSE", "on pause", 4);
        A05 = enumC15550fT5;
        EnumC15550fT enumC15550fT6 = new EnumC15550fT(EnumC15660fh.A0D, "ON_STOP", "on stop", 5);
        A09 = enumC15550fT6;
        EnumC15550fT enumC15550fT7 = new EnumC15550fT(EnumC15660fh.A08, "ON_DESTROY", "on destroy", 6);
        A04 = enumC15550fT7;
        EnumC15550fT enumC15550fT8 = new EnumC15550fT(EnumC15660fh.A0A, "ON_RESTART", "on restart", 7);
        A06 = enumC15550fT8;
        EnumC15550fT enumC15550fT9 = new EnumC15550fT(EnumC15660fh.A0F, "UNDEFINED", "undefined", 8);
        A0B = enumC15550fT9;
        A02 = new EnumC15550fT[]{enumC15550fT, enumC15550fT2, enumC15550fT3, enumC15550fT4, enumC15550fT5, enumC15550fT6, enumC15550fT7, enumC15550fT8, enumC15550fT9};
        A01 = C09990Nr.A00("ActivityLifecycleState");
    }

    public static EnumC15550fT valueOf(String str) {
        return (EnumC15550fT) Enum.valueOf(EnumC15550fT.class, str);
    }

    public static EnumC15550fT[] values() {
        return (EnumC15550fT[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        String strA12;
        StringBuilder sbA0o = AnonymousClass001.A0o("[ActivityLifecycleState ");
        sbA0o.append(AbstractC17840l7.A00(name()));
        sbA0o.append(" - ");
        sbA0o.append(this.friendlyName);
        sbA0o.append("\n LifeCycle: \n");
        EnumC15660fh enumC15660fh = this.lifecycleState;
        if (enumC15660fh != null) {
            strA12 = AbstractC10760Rg.A12("Lifecycle ", enumC15660fh.name(), "(", enumC15660fh.mTriedToFindLifecycleNum ? Integer.toString(enumC15660fh.mLifecycleNum) : "not yet inited", ")");
        } else {
            strA12 = "<N/A>";
        }
        sbA0o.append(strA12);
        sbA0o.append("\n What Codes [Maybe ");
        C15920gA c15920gA = this.activityThreadHandlerWhatCodes;
        sbA0o.append(c15920gA.A04.length);
        sbA0o.append(" items]: [ \n");
        c15920gA.A00(sbA0o);
        sbA0o.append("\n Binder Codes [Maybe ");
        C15680fj c15680fj = this.appThreadBinderCodes;
        sbA0o.append(c15680fj.A04.length);
        sbA0o.append(" items]: [ \n");
        c15680fj.A00(sbA0o);
        return AnonymousClass001.A0e(" \n ]", sbA0o);
    }

    public EnumC15550fT(EnumC15660fh enumC15660fh, C15680fj c15680fj, C15920gA c15920gA, String str, String str2, int i) {
        super(str, i);
        this.friendlyName = str2;
        this.lifecycleState = enumC15660fh;
        c15920gA = c15920gA == null ? new C15920gA("what", new C15900g8[0]) : c15920gA;
        this.activityThreadHandlerWhatCodes = c15920gA;
        c15680fj = c15680fj == null ? new C15680fj("binder", new C15670fi[0]) : c15680fj;
        this.appThreadBinderCodes = c15680fj;
        c15920gA.A00 = this;
        c15680fj.A00 = this;
    }

    public EnumC15550fT(EnumC15660fh enumC15660fh, String str, String str2, int i) {
        this(enumC15660fh, null, null, str, str2, i);
    }
}
