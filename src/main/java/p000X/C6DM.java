package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;

/* renamed from: X.6DM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DM {
    public static final C6DM A00 = new C6DM();

    /* JADX WARN: Multi-variable type inference failed */
    public final C130846Do A00(C6DJ c6dj, InterfaceC164537mL interfaceC164537mL, boolean z) {
        Uri uriBJX;
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0) {
                int iAZp = c6dj.AZp(0);
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (iAZp == 9) {
                    if (C18N.A1X(C1CO.A08(), 36323023756480256L)) {
                    }
                } else if (iAZp != 4) {
                    return null;
                }
                Uri uriBNk = interfaceC164537mL.BNk(c6dj);
                if (uriBNk != null && (uriBJX = interfaceC164537mL.BJX(c6dj)) != null) {
                    String strAWk = interfaceC164537mL.AWk(c6dj);
                    Long nullableLong = ecs.mResultSet.getNullableLong(0, 22);
                    Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 31);
                    if (nullableInteger == null) {
                        nullableInteger = ecs.mResultSet.getNullableInteger(0, 33);
                    }
                    Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 32);
                    if (nullableInteger2 == null) {
                        nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 34);
                    }
                    C140756iD c140756iD = new C140756iD();
                    String string = ecs.mResultSet.getString(0, 171);
                    c140756iD.A0G = string;
                    if (string == null) {
                        C2N6.A07(string, "id");
                        throw C0RU.createAndThrow();
                    }
                    Parcelable.Creator creator = VideoDataSource.CREATOR;
                    C45V c45v = new C45V();
                    c45v.A07 = strAWk;
                    c45v.A03 = uriBNk;
                    c45v.A04 = C4DM.A05;
                    c140756iD.A00(ImmutableList.m411of((Object) new VideoDataSource(c45v)));
                    c140756iD.A0C = uriBJX;
                    c140756iD.A06 = nullableInteger != null ? nullableInteger.intValue() : -1;
                    c140756iD.A03 = nullableInteger2 != null ? nullableInteger2.intValue() : -1;
                    c140756iD.A07 = nullableLong != null ? nullableLong.longValue() : -1L;
                    Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 23);
                    c140756iD.A0A = nullableLong2 != null ? nullableLong2.longValue() : 0L;
                    Long nullableLong3 = ecs.mResultSet.getNullableLong(0, 24);
                    c140756iD.A08 = nullableLong3 != null ? nullableLong3.longValue() : 0L;
                    c140756iD.A0D = EnumC55022cq.VIDEO_ATTACHMENT;
                    Comparator comparator = MediaResource.A1H;
                    C5VS c5vs = new C5VS();
                    c5vs.A0G = uriBNk;
                    c5vs.A0F = uriBJX;
                    c5vs.A07(interfaceC164537mL.BNh());
                    c5vs.A04 = nullableInteger != null ? nullableInteger.intValue() : 0;
                    c5vs.A00 = nullableInteger2 != null ? nullableInteger2.intValue() : 0;
                    c5vs.A08 = nullableLong != null ? nullableLong.longValue() : 0L;
                    c5vs.A06(C5VT.A0T);
                    c140756iD.A0E = new MediaResource(c5vs);
                    c140756iD.A0M = z;
                    c140756iD.A0J = C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(0, 205), true);
                    VideoAttachment videoAttachment = new VideoAttachment(c140756iD);
                    C130846Do c130846Do = new C130846Do();
                    c130846Do.A00 = videoAttachment;
                    return c130846Do;
                }
            }
        }
        return null;
    }
}
