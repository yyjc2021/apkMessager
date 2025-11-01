package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;

/* renamed from: X.Iiq */
/* loaded from: classes8.dex */
public final class C39195Iiq extends CustomFrameLayout {
    public static boolean A0q;
    public static final MediaResourceSendSource A0r;
    public static final MediaResourceSendSource A0s;
    public View A00;
    public C0X0 A01;
    public GridLayoutManager A02;
    public RecyclerView A03;
    public DialogC37024HhJ A04;
    public ImageWithTextView A05;
    public ImageWithTextView A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public C273418w A0M;
    public C273418w A0N;
    public C273418w A0O;
    public LithoView A0P;
    public LithoView A0Q;
    public ComposerInitParamsSpec$ComposerLaunchSource A0R;
    public Folder A0S;
    public C34698Gdq A0T;
    public InterfaceC44523Ky5 A0U;
    public JQ3 A0V;
    public J6S A0W;
    public C41706Jm9 A0X;
    public InterfaceC44103Kr9 A0Y;
    public InterfaceC44607KzR A0Z;
    public C37524HsJ A0a;
    public J3H A0b;
    public C40261J7b A0c;
    public ThreadKey A0d;
    public ThreadSummary A0e;
    public MigColorScheme A0f;
    public C43961wV A0g;
    public Capabilities A0h;
    public Integer A0i;
    public Long A0j;
    public String A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public String[] A0p;

    static {
        C5VY c5vy = C5VY.A0L;
        C5VZ c5vz = C5VZ.A07;
        A0s = new MediaResourceSendSource(c5vy, c5vz);
        A0r = new MediaResourceSendSource(C5VY.A0K, c5vz);
    }

    public static final void A00(FbUserSession fbUserSession, C39195Iiq c39195Iiq) {
        String str;
        LithoView lithoView = c39195Iiq.A0Q;
        if (lithoView == null) {
            str = "partialPermissionView";
        } else {
            MigColorScheme migColorScheme = c39195Iiq.A0f;
            str = "colorScheme";
            if (migColorScheme != null) {
                lithoView.A11(new C24921Bna(migColorScheme, new C29691Dwk(12, c39195Iiq, fbUserSession), migColorScheme.BHB()));
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A01(C39195Iiq c39195Iiq) {
        c39195Iiq.A0a.A0J();
        JQ3 jq3 = c39195Iiq.A0V;
        SwipeableMediaTrayContainerView.A01(jq3.A00, jq3.A01);
        InterfaceC44607KzR interfaceC44607KzR = c39195Iiq.A0Z;
        if (interfaceC44607KzR != null) {
            interfaceC44607KzR.BuW();
        }
    }

    public static final void A02(C39195Iiq c39195Iiq, RequestPermissionsConfig requestPermissionsConfig) {
        String str = c39195Iiq.A0k;
        if (str != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C7ZY) C273418w.A0D(c39195Iiq.A0B)).A00), "msg_media_picker_permission_screen_did_show");
            if (c62112rgA0A.isSampled()) {
                AbstractC36437HSs.A1O(c62112rgA0A, str);
            }
        }
        InterfaceC44607KzR interfaceC44607KzR = c39195Iiq.A0Z;
        if (interfaceC44607KzR != null) {
            String[] strArr = c39195Iiq.A0p;
            if (strArr != null) {
                interfaceC44607KzR.AHh(requestPermissionsConfig, new C39007Ief(c39195Iiq, 3), strArr);
            } else {
                C24750yX.A0O("storagePermissions");
                throw C0RU.createAndThrow();
            }
        }
    }

    public static final void A03(C39195Iiq c39195Iiq, MediaResource mediaResource) {
        if (c39195Iiq.A0c != null) {
            ((C40371pX) C273418w.A0D(c39195Iiq.A0A)).A00("Edit media", C0RG.A03);
            String str = c39195Iiq.A0k;
            if (str != null) {
                ((C7ZY) C273418w.A0D(c39195Iiq.A0B)).A00(c39195Iiq.A0R, c39195Iiq.A0d, str, AbstractC31971Xk.A00(c39195Iiq.getContext()));
            }
            C40261J7b c40261J7b = c39195Iiq.A0c;
            if (c40261J7b != null) {
                C24750yX.A0G(mediaResource, 0);
                MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                builder.A0E = C6HV.A17;
                builder.A0A = C6HZ.A05;
                builder.A04(AnonymousClass001.A0t());
                builder.A0b = true;
                builder.A0O = str;
                builder.A0G = mediaResource;
                builder.A0D = C6HY.A09;
                builder.A05 = c40261J7b.A04;
                builder.A06 = c40261J7b.A05;
                MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
                NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(AbstractC22351AkC.A00(618));
                C0X0 c0x0 = c40261J7b.A01;
                C4C1 c4c1A06 = (C4C1) c0x0.A0a("montage_composer");
                if (c4c1A06 == null) {
                    c4c1A06 = MontageComposerFragment.A06(montageComposerFragmentParamsA00, navigationTriggerA03);
                }
                if (!c4c1A06.isAdded()) {
                    c4c1A06.A1G(new C0A7(c0x0), "montage_composer", true);
                }
            }
            A01(c39195Iiq);
            InterfaceC44523Ky5 interfaceC44523Ky5 = c39195Iiq.A0U;
            if (interfaceC44523Ky5 != null) {
                interfaceC44523Ky5.A8K();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C39195Iiq c39195Iiq, boolean z) {
        String str;
        RecyclerView recyclerView = c39195Iiq.A03;
        if (recyclerView == null) {
            str = "recyclerView";
        } else {
            recyclerView.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
            if (z) {
                C41709JmE c41709JmE = (C41709JmE) C273418w.A0D(c39195Iiq.A0F);
                String[] strArr = c39195Iiq.A0p;
                if (strArr == null) {
                    str = "storagePermissions";
                } else if (c41709JmE.A01()) {
                    boolean z2 = C41709JmE.A00(c41709JmE, strArr) ? false : true;
                    LithoView lithoView = c39195Iiq.A0Q;
                    if (lithoView != null) {
                        lithoView.setVisibility(z2 ? 0 : 8);
                        return;
                    }
                    str = "partialPermissionView";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A0U() throws Resources.NotFoundException {
        C41706Jm9 c41706Jm9;
        String string;
        C41709JmE c41709JmE = (C41709JmE) C273418w.A0D(this.A0F);
        String[] strArr = this.A0p;
        if (strArr == null) {
            C24750yX.A0O("storagePermissions");
            throw C0RU.createAndThrow();
        }
        if (c41709JmE.A02(strArr)) {
            Folder folder = this.A0S;
            C34698Gdq c34698Gdq = this.A0T;
            if (folder == null) {
                MediaResourceSendSource mediaResourceSendSource = A0s;
                Preconditions.checkNotNull(mediaResourceSendSource);
                c34698Gdq.DCN(new LocalMediaLoaderParams(mediaResourceSendSource, null, Integer.MAX_VALUE, true, true, true));
                c41706Jm9 = this.A0X;
                string = AbstractC36437HSs.A0S(this).getString(2132033806);
            } else {
                c34698Gdq.DCN(new LocalMediaLoaderParams(LocalMediaLoaderParams.A08, folder.A04, Integer.MAX_VALUE, true, true, true));
                c41706Jm9 = this.A0X;
                string = folder.A03;
            }
            c41706Jm9.A02(string);
        }
    }

    public final void A0V(Integer num) {
        LithoView lithoView;
        int i;
        C24750yX.A0G(num, 0);
        if (this.A0i != num) {
            this.A0i = num;
            A0U();
            C41706Jm9 c41706Jm9 = this.A0X;
            c41706Jm9.A0H = num;
            if (c41706Jm9.A01 != null) {
                c41706Jm9.A0F.setText(c41706Jm9.A0I);
                CharSequence charSequence = c41706Jm9.A0G;
                BetterTextView betterTextView = c41706Jm9.A0E;
                betterTextView.setText(charSequence);
                betterTextView.setVisibility(charSequence == null ? 8 : 0);
                if (c41706Jm9.A0K && c41706Jm9.A0H == C0RG.A01) {
                    lithoView = c41706Jm9.A07;
                    lithoView.A11(new C24915BnU(c41706Jm9.A0A, new C29680DwZ(c41706Jm9, 8), true));
                    i = 0;
                } else {
                    lithoView = c41706Jm9.A07;
                    i = 8;
                }
                lithoView.setVisibility(i);
                c41706Jm9.A0B.setVisibility(8);
                Context context = c41706Jm9.A01;
                int iA08 = context == null ? 0 : AbstractC36436HSr.A08(context.getResources());
                c41706Jm9.A03.setPadding(iA08, 0, iA08, 0);
                C41706Jm9.A01(c41706Jm9);
            }
            J6S j6s = this.A0W;
            if (j6s != null) {
                j6s.A08.setVisibility(0);
                j6s.A09.setVisibility(0);
            }
            this.A0a.A0I = num;
            if (num == C0RG.A00) {
                RecyclerView recyclerView = this.A03;
                if (recyclerView == null) {
                    C24750yX.A0O("recyclerView");
                    throw C0RU.createAndThrow();
                }
                recyclerView.A0z(0);
            }
        }
    }
}
