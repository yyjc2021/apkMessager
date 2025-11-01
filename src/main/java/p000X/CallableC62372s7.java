package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.service.model.UpdateProfilePicUriWithFilePathParams;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.ProfilePicUriWithFilePath;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.2s7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC62372s7 implements Callable {

    /* renamed from: $t */
    public final int f157$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public CallableC62372s7(FbUserSession fbUserSession, CallerContext callerContext, C2CD c2cd, C53962ak c53962ak, UserKey userKey, int i) {
        this.f157$t = i;
        this.A04 = c53962ak;
        this.A02 = c2cd;
        if (i != 0) {
            this.A03 = userKey;
            this.A00 = callerContext;
        } else {
            this.A00 = callerContext;
            this.A03 = userKey;
        }
        this.A01 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ee A[Catch: all -> 0x0131, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001e, B:9:0x002a, B:11:0x002e, B:13:0x0032, B:15:0x0036, B:17:0x0042, B:19:0x0056, B:21:0x005c, B:23:0x0060, B:34:0x00c6, B:36:0x00cb, B:47:0x00ea, B:48:0x00ed, B:49:0x00ee, B:33:0x00b8, B:44:0x00e1, B:29:0x009b, B:31:0x00b2), top: B:77:0x001e, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a4 A[Catch: IOException -> 0x0217, TryCatch #1 {IOException -> 0x0217, blocks: (B:54:0x0153, B:57:0x0161, B:59:0x018f, B:61:0x0197, B:62:0x01a0, B:64:0x01a4, B:66:0x01b3, B:68:0x01cb, B:70:0x01f2), top: B:78:0x0153 }] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws IOException {
        C4AG c4agA09;
        ProfilePicUriWithFilePath profilePicUriWithFilePath;
        String str;
        FileInputStream fileInputStream;
        C2EG c2eg;
        int i = this.f157$t;
        C53962ak c53962ak = (C53962ak) this.A04;
        if (i != 0) {
            C2CD c2cd = (C2CD) this.A02;
            UserKey userKey = (UserKey) this.A03;
            CallerContext callerContext = (CallerContext) this.A00;
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            synchronized (c53962ak) {
                User userA00 = ((C48332Ba) AbstractC29061Hl.A06(fbUserSession, 65744)).A00(userKey);
                if (userA00 == null || (profilePicUriWithFilePath = userA00.A2T) == null || profilePicUriWithFilePath.filePath == null || (str = profilePicUriWithFilePath.profilePicUri) == null || !str.equals(c2cd.A05.toString())) {
                    C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                    CallableC62372s7 callableC62372s7 = new CallableC62372s7(fbUserSession, callerContext, c2cd, c53962ak, userKey, 0);
                    C1IT c1it = (C1IT) c53962ak.A04.A00.get();
                    c1i7.A05 = callableC62372s7;
                    c1i7.A03("FetchProfileImage");
                    c1i7.A02("ForNonUiThread");
                    ListenableFuture listenableFutureA03 = c1it.A03(c1i7.A01(), "None");
                    C53972al c53972al = new C53972al();
                    c53972al.A01 = listenableFutureA03;
                    C1E6.A0E(new C62922t0(c53972al, 3), listenableFutureA03, C1E5.A01);
                    c4agA09 = c53972al;
                } else {
                    File fileA0G = AnonymousClass001.A0G(profilePicUriWithFilePath.filePath);
                    C2C8 c2c8 = c2cd.A07;
                    C24750yX.A0C(c2c8);
                    C2D2 c2d2A03 = null;
                    if (fileA0G.exists() && !fileA0G.isDirectory()) {
                        if (c53962ak.A00 == null) {
                            c53962ak.A00 = new C4E1(new C2B4(null, null, null, 0, 0)).A01();
                        }
                        try {
                            try {
                                fileInputStream = new FileInputStream(fileA0G);
                                try {
                                    c2eg = c53962ak.A00;
                                } catch (Throwable th) {
                                    fileInputStream.close();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                C18960nH.A0I("DefaultProfileImageFetcher", "[ProfileImage] Failed to decode image file", th2);
                            }
                            if (c2eg == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C54292bT c54292bTA00 = c2eg.A00(fileInputStream, (int) fileA0G.length());
                            fileInputStream.close();
                            fileA0G.getCanonicalPath();
                            C2D2 c2d2A032 = C2D2.A03(c54292bTA00);
                            C24750yX.A0C(c2d2A032);
                            C2CF c2cf = new C2CF(c2d2A032);
                            try {
                                c2cf.A07();
                                C4LQ c4lqAMc = ((C2DX) C273418w.A0D(c53962ak.A05)).AMc(c2c8, c2cf, C54572by.A03, c2cf.A05());
                                if (c4lqAMc != null) {
                                    c2d2A03 = C2D2.A03(c4lqAMc);
                                }
                            } catch (Throwable th3) {
                                C2CF.A03(c2cf);
                                C18960nH.A0O("DefaultProfileImageFetcher", "[ProfileImage] Failed to decode image format: %s", c2cf.A07, th3);
                            }
                            c2cf.close();
                            if (c2d2A03 != null) {
                                C113515Ue c113515Ue = new C113515Ue();
                                c113515Ue.A0A(c2d2A03);
                                c4agA09 = c113515Ue;
                            }
                        } catch (Throwable th4) {
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            throw th4;
                        }
                    }
                }
            }
        } else {
            C2DT c2dt = (C2DT) C273418w.A0D(c53962ak.A06);
            final C2CD c2cd2 = (C2CD) this.A02;
            Object obj = this.A00;
            c4agA09 = c2dt.A09(c2cd2, obj);
            UserKey userKey2 = (UserKey) this.A03;
            FbUserSession fbUserSession2 = (FbUserSession) this.A01;
            try {
                final User userA002 = ((C48332Ba) AbstractC29061Hl.A06(fbUserSession2, 65744)).A00(userKey2);
                if (userA002 != null && userKey2 != null) {
                    InterfaceC90034Hy interfaceC90034HyAm0 = ((C4KP) C273418w.A0D(c53962ak.A02)).Am0(c2cd2, obj);
                    InterfaceC76643fi interfaceC76643fiBER = ((C4K8) ((C2CI) C273418w.A0D(c53962ak.A07)).A0B.get()).BER();
                    final C03G c03g = new C03G();
                    C24750yX.A0F(interfaceC90034HyAm0);
                    if (interfaceC76643fiBER.BRV(interfaceC90034HyAm0)) {
                        InterfaceC76133eY interfaceC76133eYBAh = interfaceC76643fiBER.BAh(interfaceC90034HyAm0);
                        if (interfaceC76133eYBAh instanceof C114045Wp) {
                            C114045Wp c114045Wp = (C114045Wp) interfaceC76133eYBAh;
                            c03g.element = c114045Wp;
                            c114045Wp.A00.getCanonicalPath();
                            if (c03g.element != null) {
                                if (C18N.A1X(C1CO.A08(), 2342169241307864064L)) {
                                    final C101024nf c101024nf = (C101024nf) AbstractC29061Hl.A06(fbUserSession2, 49395);
                                    C273418w.A0E(c53962ak.A08).execute(new Runnable() { // from class: X.3Zd
                                        public static final String __redex_internal_original_name = "MessengerProfileImageFetcher$tryUpdateFileCache$1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C101024nf c101024nf2 = c101024nf;
                                            C1CP c1cp = new C1CP();
                                            c1cp.A02(userA002);
                                            c1cp.A0i = new ProfilePicUriWithFilePath(c2cd2.A05.toString(), ((C114045Wp) c03g.element).A00.getCanonicalPath());
                                            c101024nf2.A01(C24750yX.A07(new User(c1cp)));
                                        }
                                    });
                                    return c4agA09;
                                }
                                Bundle bundleA0G = C18N.A0G();
                                ProfilePicUriWithFilePath profilePicUriWithFilePath2 = new ProfilePicUriWithFilePath(c2cd2.A05.toString(), ((C114045Wp) c03g.element).A00.getCanonicalPath());
                                UpdateProfilePicUriWithFilePathParams updateProfilePicUriWithFilePathParams = new UpdateProfilePicUriWithFilePathParams();
                                updateProfilePicUriWithFilePathParams.A00 = userKey2;
                                updateProfilePicUriWithFilePathParams.A01 = profilePicUriWithFilePath2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                bundleA0G.putParcelable("updateProfilePicUriWithFilePathParams", updateProfilePicUriWithFilePathParams);
                                C24750yX.A0F(C1ER.A00(C1EO.A00(bundleA0G, fbUserSession2, CallerContext.A06(C53962ak.class), (BlueServiceOperationFactory) C273418w.A0D(c53962ak.A01), "update_profile_pic_uri_with_file_path", 1888000751), true));
                                return c4agA09;
                            }
                        }
                    } else if (c03g.element != null) {
                    }
                }
            } catch (IOException e) {
                C18960nH.A0I("DefaultProfileImageFetcher", "Update file cache failed.", e);
                return c4agA09;
            }
        }
        return c4agA09;
    }
}
