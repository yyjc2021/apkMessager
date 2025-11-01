package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class JTP {
    public FbUserSession A00;
    public C0M4 A01;
    public C41910JrZ A02;
    public C41977Jt8 A03;
    public ImmutableList A04;

    public static void A00(JTP jtp) {
        ImmutableList immutableList = jtp.A04;
        C6HZ c6hz = C6HZ.A02;
        if (!immutableList.contains(c6hz) || c6hz.equals(jtp.A03.A04()) || jtp.A02.A03() == null) {
            return;
        }
        ((C470925g) jtp.A01.get()).A01("CLOSE_CAMERA_TIME_OUT_TAG", 3000L);
    }
}
