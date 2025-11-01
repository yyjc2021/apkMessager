package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;

/* renamed from: X.6DR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DR {
    public static final C6DR A00 = new C6DR();

    /* JADX WARN: Multi-variable type inference failed */
    public final C6FQ A00(FbUserSession fbUserSession, C1292667d c1292667d, C6DJ c6dj) {
        int iOptInt;
        C6FQ c6fqA02;
        InterfaceC114275Yq interfaceC114275YqBPU;
        C139056fG c139056fGAgD;
        C24750yX.A0G(c1292667d, 2);
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0) {
                Integer numBPX = c6dj.BPX();
                if (numBPX == null || (iOptInt = numBPX.intValue()) == 0) {
                    Object objBPU = c6dj.BPU();
                    iOptInt = objBPU != null ? ((AbstractC187648sH) objBPU).A00.optInt(TraceFieldType.ContentType) : 0;
                }
                if (c6dj.AZp(0) == 7 && ((((iOptInt != 2000 && iOptInt != 3006) || ((C139796gU) c1292667d.A02.A00.get()).A00() || !C18N.A1X(C1CO.A08(), 36321082428507396L)) && C1292667d.A03.contains(Integer.valueOf(iOptInt))) || C24750yX.areEqual(ecs.mResultSet.getString(0, 42), AbstractC165597oP.A00(774)))) {
                    C138866et c138866et = C138866et.A01;
                    int iB3w = c138866et.B3w(c6dj);
                    Object objBPU2 = c6dj.BPU();
                    if (((objBPU2 != null ? ((AbstractC187648sH) objBPU2).A09("target_type", EnumC138876eu.A1A) : null) != EnumC138876eu.A0v || (((interfaceC114275YqBPU = c6dj.BPU()) != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && c139056fGAgD.A0E() != null) || !C18N.A1X(C1CO.A08(), 36321082428704007L))) && (c6fqA02 = new C134206Ru(c138866et).A02(fbUserSession, c6dj)) != null) {
                        Context context = c1292667d.A00;
                        FbUserSession fbUserSession2 = c1292667d.A01;
                        Integer numValueOf = Integer.valueOf(iOptInt);
                        Integer numValueOf2 = Integer.valueOf(iB3w);
                        Iterator it = AbstractC16250gj.A1H(new C138916ey((C138896ew) C1Y5.A00("com_facebook_messaging_msys_thread_xma_plugins_interfaces_metadata_XmaMetadataInterfaceSpec", "All", new Object[]{context, c6dj, fbUserSession2, numValueOf, numValueOf2})), new C138916ey((C138896ew) C1Y5.A00("com_facebook_messaging_msys_thread_xma_plugins_interfaces_metadata_XmaMetadataInterfaceSpec", "ClientLoggingMetadata", new Object[]{context, c6dj, fbUserSession2, numValueOf, numValueOf2}))).iterator();
                        while (it.hasNext()) {
                            ((C138916ey) it.next()).A00.A00.DIX(c6fqA02);
                        }
                        return c6fqA02;
                    }
                }
            }
        }
        return null;
    }
}
