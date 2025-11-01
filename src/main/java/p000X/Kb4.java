package p000X;

import android.content.Context;
import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class Kb4 implements Callable {

    /* renamed from: $t */
    public final int f2468$t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public Kb4(FbUserSession fbUserSession, String str, String str2, int i) {
        this.f2468$t = i;
        if (3 - i != 0) {
            this.A02 = str;
            this.A01 = str2;
        } else {
            this.A01 = str;
            this.A02 = str2;
        }
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00d8 A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws IOException {
        Object obj;
        String str;
        GraphQlQueryParamSet graphQlQueryParamSetA0E;
        String str2;
        Class cls;
        long j;
        String str3;
        int i;
        boolean z;
        boolean z2;
        int i2;
        String str4;
        switch (this.f2468$t) {
            case 0:
                return AbstractC54061QnR.A01((Context) this.A00, this.A01, this.A02);
            case 1:
                Context context = (Context) this.A00;
                String str5 = this.A01;
                String str6 = this.A02;
                C52738PsW c52738PsW = C60F.A01;
                if (c52738PsW == null) {
                    synchronized (C52738PsW.class) {
                        c52738PsW = C60F.A01;
                        if (c52738PsW == null) {
                            QYF qyfA00 = C60F.A00(context);
                            c52738PsW = new C52738PsW();
                            c52738PsW.A00 = qyfA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C60F.A01 = c52738PsW;
                        }
                    }
                }
                C5NP c5npA00 = c52738PsW.A00(context, str5, str6);
                if (str6 != null && (obj = c5npA00.A00) != null) {
                    C5MM.A01.A00.A05(str6, obj);
                }
                return c5npA00;
            case 2:
                String str7 = this.A01;
                URL url = new URL(str7);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                InputStream inputStreamOpenStream = url.openStream();
                try {
                    Scanner scanner = new Scanner(inputStreamOpenStream, "UTF-8");
                    while (scanner.hasNextLine()) {
                        try {
                            String strNextLine = scanner.nextLine();
                            try {
                                C24750yX.A0F(strNextLine);
                                Integer.parseInt(strNextLine);
                                String strNextLine2 = scanner.nextLine();
                                C24750yX.A0C(strNextLine2);
                                Matcher matcher = AbstractC41548JjQ.A00.matcher(strNextLine2);
                                if (!matcher.find()) {
                                    throw AnonymousClass001.A0L("Malformed srt file.");
                                }
                                String strGroup = matcher.group(1);
                                String strGroup2 = matcher.group(2);
                                if (strGroup == null || strGroup2 == null) {
                                    throw AnonymousClass001.A0L("Malformed srt file.");
                                }
                                int[] iArr = {AbstractC41548JjQ.A00(strGroup), AbstractC41548JjQ.A00(strGroup2)};
                                sbA0k.setLength(0);
                                while (scanner.hasNextLine()) {
                                    String strNextLine3 = scanner.nextLine();
                                    C24750yX.A0F(strNextLine3);
                                    if (strNextLine3.length() != 0) {
                                        if (sbA0k.length() != 0) {
                                            sbA0k.append(System.lineSeparator());
                                        }
                                        sbA0k.append(AbstractC22352AkD.A0y("</?[biu]*>|\\{/?[biu]*\\}|\\{\\\\a.*\\}|</?font[^>]*>").A01(strNextLine3, ""));
                                    } else if (sbA0k.length() <= 0) {
                                        arrayListA0t.add(new C59564TsT(iArr[0], iArr[1], C24750yX.A03(sbA0k)));
                                    }
                                }
                                if (sbA0k.length() <= 0) {
                                }
                            } catch (NumberFormatException unused) {
                                throw AnonymousClass001.A0L("Malformed srt file.");
                            }
                        } finally {
                        }
                    }
                    scanner.close();
                    if (inputStreamOpenStream != null) {
                        inputStreamOpenStream.close();
                    }
                    C40798JSx c40798JSx = new C40798JSx(this.A02, null, (C59564TsT[]) arrayListA0t.toArray(new C59564TsT[0]), false);
                    ((BKBloksSubtitlePlugin) this.A00).A0J.put(str7, c40798JSx);
                    return c40798JSx;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(inputStreamOpenStream, th);
                        throw th2;
                    }
                }
            case 3:
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06(AbstractC76793hO.A00(26), this.A01);
                graphQlQueryParamSetA0U.A06("game_id", this.A02);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38066I6h.class, null, "InstantGameContextPlayersQuery", null, "fbandroid", null, 956602939, 0, 2323475676L, 2323475676L, false, true));
                AbstractC93754aD.A1B(c84793wtA0F, false);
                C1OB c1ob = (C1OB) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 16586);
                AbstractC36438HSt.A1N(c84793wtA0F);
                return c1ob.A06(c84793wtA0F);
            case 4:
                str = null;
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A02, "matching_key");
                graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, this.A01, "game");
                str2 = "input";
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                cls = C38068I6j.class;
                j = 431442734;
                str3 = "fbandroid";
                i = -2027618505;
                z = false;
                z2 = true;
                i2 = 384;
                str4 = "InstantGameMatchPlayerJoinQueueMutation";
                break;
            default:
                str = null;
                C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A02, "match_tag");
                graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q2, this.A01, "app_id");
                str2 = "input";
                GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0E, "input");
                cls = C45888Lls.class;
                j = 784449737;
                str3 = "fbandroid";
                i = 698896094;
                z = false;
                z2 = true;
                i2 = 384;
                str4 = "InstantGameMatchPlayerOfflineMutation";
                break;
        }
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(cls, str4, str, str2, str3, i, i2, j, j, z, z2));
        C1OB c1ob2 = (C1OB) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 16586);
        AbstractC36438HSt.A1N(c99824lLA02);
        return c1ob2.A04(c99824lLA02);
    }

    public Kb4(Object obj, String str, String str2, int i) {
        this.f2468$t = i;
        this.A00 = obj;
        this.A01 = str;
        this.A02 = str2;
    }
}
