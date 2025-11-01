package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment;
import com.facebook.orca.threadview.DownloadAttachmentDialogFragment;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.concurrent.CancellationException;

/* renamed from: X.EYr */
/* loaded from: classes7.dex */
public final class C30632EYr extends C4CG {

    /* renamed from: $t */
    public final int f1717$t;
    public final Object A00;

    public C30632EYr(Object obj, int i) {
        this.f1717$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        String str;
        switch (this.f1717$t) {
            case 0:
                C34674GdS c34674GdS = (C34674GdS) this.A00;
                synchronized (c34674GdS) {
                    CallerContext callerContext = C34674GdS.A0C;
                    c34674GdS.A05 = null;
                }
                GBX gbx = c34674GdS.A09.A00;
                synchronized (gbx) {
                    C1OF c1of = gbx.A08;
                    FbUserSession fbUserSession = gbx.A01;
                    C06G c06g = gbx.A04;
                    c1of.A0A(fbUserSession, ImmutableList.copyOf((Collection) c06g), "MessageRefresher");
                    gbx.A03.clear();
                    gbx.A02.clear();
                    c06g.clear();
                    gbx.A00++;
                    gbx.A09 = null;
                }
                return;
            case 1:
                ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment = (ChangeDisplayNameSettingsFragment) this.A00;
                C33953Fym c33953Fym = changeDisplayNameSettingsFragment.A05;
                if (c33953Fym != null) {
                    GPW gpw = changeDisplayNameSettingsFragment.A07;
                    if (gpw == null) {
                        str = "editProfileLogger";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    GPW.A01(gpw, "edit_name_change_completed");
                    c33953Fym.A00.finish();
                    return;
                }
                return;
            default:
                OperationResult operationResultA0B = ECH.A0B(obj);
                DownloadAttachmentDialogFragment downloadAttachmentDialogFragment = (DownloadAttachmentDialogFragment) this.A00;
                Object objA09 = operationResultA0B.A09();
                C24750yX.A0K(objA09, AbstractC76793hO.A00(196));
                Uri uri = (Uri) objA09;
                if (uri == null) {
                    throw AnonymousClass001.A0O();
                }
                Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA08.setDataAndType(uri, downloadAttachmentDialogFragment.A0A);
                Intent intentA082 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA082.setData(uri);
                Context context = downloadAttachmentDialogFragment.A00;
                str = "context";
                if (context == null) {
                    C24750yX.A0O(str);
                } else if (GPM.A00(context, intentA08)) {
                    C06I c06i = downloadAttachmentDialogFragment.A08;
                    if (c06i != null) {
                        C10E c10eA02 = c06i.A02();
                        Context context2 = downloadAttachmentDialogFragment.A00;
                        if (context2 != null) {
                            c10eA02.A0B(context2, intentA08);
                            downloadAttachmentDialogFragment.A10();
                            return;
                        }
                        C24750yX.A0O(str);
                    }
                    C24750yX.A0O("secureContextHelper");
                } else {
                    Context context3 = downloadAttachmentDialogFragment.A00;
                    if (context3 != null) {
                        if (GPM.A00(context3, intentA082)) {
                            C06I c06i2 = downloadAttachmentDialogFragment.A08;
                            if (c06i2 != null) {
                                C10E c10eA022 = c06i2.A02();
                                Context context4 = downloadAttachmentDialogFragment.A00;
                                if (context4 != null) {
                                    c10eA022.A0B(context4, intentA082);
                                    downloadAttachmentDialogFragment.A10();
                                    return;
                                }
                            }
                            C24750yX.A0O("secureContextHelper");
                        } else {
                            C125865w9 c125865w9 = downloadAttachmentDialogFragment.A09;
                            if (c125865w9 == null) {
                                str = "errorDialogs";
                            } else {
                                Context context5 = downloadAttachmentDialogFragment.A00;
                                if (context5 != null) {
                                    GD1 gd1 = new GD1(context5.getResources());
                                    Context context6 = downloadAttachmentDialogFragment.A00;
                                    if (context6 != null) {
                                        gd1.A05 = AbstractC22360AkL.A0q(context6);
                                        gd1.A00(2132018757);
                                        C24750yX.A0F(c125865w9.A01(c125865w9.A00, new GRP(gd1)));
                                        downloadAttachmentDialogFragment.A10();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
                throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        String str;
        switch (this.f1717$t) {
            case 0:
                C34674GdS c34674GdS = (C34674GdS) this.A00;
                synchronized (c34674GdS) {
                    CallerContext callerContext = C34674GdS.A0C;
                    c34674GdS.A05 = null;
                }
                if (th instanceof FQI) {
                    C34674GdS.A00(c34674GdS);
                    return;
                } else {
                    C18960nH.A0H(C34674GdS.__redex_internal_original_name, "Refresh failed: %s", th);
                    return;
                }
            case 1:
                C24750yX.A0G(th, 0);
                ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment = (ChangeDisplayNameSettingsFragment) this.A00;
                GPW gpw = changeDisplayNameSettingsFragment.A07;
                if (gpw != null) {
                    if (changeDisplayNameSettingsFragment.A02 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C2R7 c2r7A0H = ECF.A0H("edit_name_change_failed");
                    GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                    if (graphQLErrorFromException != null) {
                        c2r7A0H.A0C(TraceFieldType.ErrorCode, graphQLErrorFromException.code);
                    } else {
                        c2r7A0H.A0E(TraceFieldType.ErrorCode, th.getMessage());
                    }
                    GPW.A00(c2r7A0H, gpw);
                    ChangeDisplayNameSettingsFragment.A02(changeDisplayNameSettingsFragment, th);
                    return;
                }
                str = "editProfileLogger";
                break;
            default:
                DownloadAttachmentDialogFragment downloadAttachmentDialogFragment = (DownloadAttachmentDialogFragment) this.A00;
                C125865w9 c125865w9 = downloadAttachmentDialogFragment.A09;
                if (c125865w9 == null) {
                    str = "errorDialogs";
                    break;
                } else {
                    Context context = downloadAttachmentDialogFragment.A00;
                    if (context != null) {
                        GD1 gd1A00 = GRP.A00(context);
                        gd1A00.A01(2132026101);
                        gd1A00.A00(2132018761);
                        GRP.A01(gd1A00, c125865w9);
                        downloadAttachmentDialogFragment.A10();
                        return;
                    }
                    str = "context";
                    break;
                }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        if (2 - this.f1717$t == 0) {
            ((C09Z) this.A00).A10();
        }
    }
}
