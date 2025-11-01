package p000X;

import android.content.ContextWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.zip.CRC32;

/* renamed from: X.OFl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50177OFl implements Runnable {
    public static final String __redex_internal_original_name = "ChangePlayerStateMutationHelper$mutate$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C48320MzE A02;
    public final /* synthetic */ MU1 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public RunnableC50177OFl(FbUserSession fbUserSession, C273418w c273418w, C48320MzE c48320MzE, MU1 mu1, String str, String str2) {
        this.A05 = str;
        this.A02 = c48320MzE;
        this.A03 = mu1;
        this.A04 = str2;
        this.A00 = fbUserSession;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        C48320MzE c48320MzE;
        MU1 mu1;
        C48321MzF c48321MzF;
        CRC32 crc32;
        MPP mpp = (MPP) C273418w.A0D(this.A01);
        String str = this.A05;
        try {
            try {
                File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0k(new ContextWrapper(mpp.A00).getFilesDir().getAbsolutePath(), File.separator, "player_state_file_path"));
                if (!fileA0G.exists()) {
                    fileA0G.mkdirs();
                }
                File fileA0F = AnonymousClass001.A0F(fileA0G, "playerState");
                fileA0F.deleteOnExit();
                FileWriter fileWriter = new FileWriter(fileA0F);
                try {
                    fileWriter.write(str);
                    try {
                        fileWriter.close();
                    } catch (IOException unused) {
                    }
                    mu1 = this.A03;
                    c48321MzF = (C48321MzF) C273418w.A0D(mu1.A03);
                    crc32 = new CRC32();
                    crc32.update(AbstractC44812L6r.A1Z(str));
                } catch (IOException unused2) {
                    fileWriter.close();
                    c48320MzE = this.A02;
                    AbstractC44810L6p.A1P("Could not generate playerState file for ChangePlayerState");
                    c48320MzE.A00();
                } catch (Throwable th) {
                    try {
                        fileWriter.close();
                        throw th;
                    } catch (IOException unused3) {
                        throw th;
                    }
                }
                try {
                    C53928Qj7 c53928Qj7 = (C53928Qj7) c48321MzF.A00(fileA0F, AbstractC44811L6q.A0n(C2L7.A02(crc32.getValue()), 8)).get();
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A04, "app_id");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, c53928Qj7.A05, "player_state_file_handle");
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45722Lj3.class, "ChangePlayerStateMutation", null, "data", "fbandroid", 689200118, 384, 1273129524L, 1273129524L, false, true));
                    C1OB c1ob = (C1OB) AbstractC165617oR.A0m(mu1.A00, this.A00, 16586);
                    AbstractC36438HSt.A1N(c99824lLA02);
                    ListenableFuture listenableFutureA04 = c1ob.A04(c99824lLA02);
                    C273418w.A0J(mu1.A02, LFk.A00(this.A02, 43), listenableFutureA04);
                } catch (InterruptedException | ExecutionException unused4) {
                    c48320MzE = this.A02;
                    c48320MzE.A00();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (IOException unused5) {
        }
    }
}
