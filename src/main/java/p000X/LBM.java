package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.location.LocationManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.util.Patterns;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.recyclerview.widget.RecyclerView;
import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;
import com.bloks.foa.extensions.regex.StringRegexUtils;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerFetchHelper;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerGatingHelper;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerSaveHelper;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.facebook.bloks.messenger.implementations.plugins.core.openurl.BloksOpenURLImplementation;
import com.facebook.caa.shared.passkey.PasskeyService;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.dsp.core.ColorData;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.fbpay.modularatmanager.BlueModularAuthTicketManagerProvider;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fxcropapp.CropActivity;
import com.facebook.fxssocache.startup.FXFBAccessLibrarySSOAndRegFlagAppJob;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.silent.SwitchAccountsSilentActivity;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.cowatch.intent.model.CowatchShareSheetOptions;
import com.facebook.messaging.dma.p041ui.MsplitContactExportWebviewLauncher;
import com.facebook.messaging.integrity.frx.messagepicker.MessagePickerFragment;
import com.facebook.messaging.integrity.frx.messagepicker.model.MessagePickerPageData;
import com.facebook.messaging.internalprefs.fxpf.FXPFDebugActivity;
import com.facebook.messaging.internalprefs.fxpf.FXPFDeviceLibraryDebugFragment;
import com.facebook.messaging.internalprefs.fxpf.FXPFLinkageCacheDebugFragment;
import com.facebook.messaging.internalprefs.fxpf.FXPFServiceCacheDebugFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.audience.picker.MontageAudiencePickerActivity;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionUpsellNuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.MobileConfigCxxChangeListener;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.nativetemplates.p080fb.action.acpsecuritykeysignin.FBACPSecurityKeySignInActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.facebook.pando.TreeJNI;
import com.facebook.pando.TreeUpdaterJNI;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.facebook.payments.checkout.addcard.AddCardActivity;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.dcp.bloks.FbInAppPurchaseFetchPriceAndBuy$evaluateImp$1;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.primitive.textinput.TextInputView;
import com.facebook.privacy.consent.bloks.messenger.MessengerPrivacyFlowBloksActivity;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.proxygen.TraceEventType;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.rendercore.text.RCTextView;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.smartcapture.capture.DefaultEvidenceRecorderProvider;
import com.facebook.smartcapture.config.ChallengeProvider;
import com.facebook.smartcapture.experimentation.DefaultSelfieCaptureExperimentConfigProvider;
import com.facebook.smartcapture.facetracker.ARDeliveryFaceTrackerModelsProvider;
import com.facebook.smartcapture.facetracker.FallingBackModelsProvider;
import com.facebook.smartcapture.facetracker.FbTrackerProvider;
import com.facebook.smartcapture.facetracker.GraphApiFaceTrackerModelsProvider;
import com.facebook.smartcapture.logging.CommonLoggingFields;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLoggerProvider;
import com.facebook.smartcapture.logging.SmartCaptureLogger;
import com.facebook.smartcapture.p109ui.XMDSSelfieCaptureUi;
import com.facebook.smartcapture.resources.XMDSResourcesProvider;
import com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory;
import com.facebook.smartcapture.resources.stringoverride.bloks.BloksStringOverrideFactory;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebookpay.logging.FBPayLoggerData;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import dalvik.annotation.optimization.NeverInline;
import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import fxcache.model.FxCalAccountLinkageInfo;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import libraries.fxcallauncher.model.FxUnifiedLauncherAddedAccount;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LBM implements InterfaceC44380Kvi {
    public final C40248J6l A00;

    public LBM(C40248J6l c40248J6l) {
        this.A00 = c40248J6l;
    }

    public static final int A00(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j * 1000));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(j2 * 1000));
        int i = calendar2.get(1) - calendar.get(1);
        return (calendar.get(2) > calendar2.get(2) || (calendar.get(2) == calendar2.get(2) && calendar.get(5) > calendar2.get(5))) ? i - 1 : i;
    }

    public static long A01(Long l, String str) {
        Calendar calendar = str != null ? Calendar.getInstance(TimeZone.getTimeZone(str)) : Calendar.getInstance();
        calendar.setTimeInMillis(l.longValue() * 1000);
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(i, i2, i3);
        return calendar2.getTimeInMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.animation.ValueAnimator] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.animation.ValueAnimator] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.HhB, android.animation.Animator, android.animation.ValueAnimator, java.lang.Object] */
    public static final ValueAnimator A02(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Collection collection;
        Object next;
        Object next2;
        Integer num;
        Integer num2;
        float[] fArr;
        String str;
        C40339JAi c40339JAiA00;
        String str2;
        ?? OfFloat = ValueAnimator.ofFloat(1.0f);
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig != null) {
            Object objA02 = c44871L9k.A02(0);
            AbstractC44810L6p.A1J(objA02);
            HTZ htzA0G = A0G(c44871L9k, 1);
            Object obj = c118825ig.A01.get(R.id._name_removed__res_0x7f0b025a);
            if (obj != null && (collection = (Collection) AbstractC26625Cgq.A00.get(objA02)) != null) {
                Iterator it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (!C24750yX.areEqual(((C26095CRo) next).A01, obj)) {
                        break;
                    }
                }
                C26095CRo c26095CRo = (C26095CRo) next;
                Aw1 aw1 = c26095CRo != null ? c26095CRo.A00 : null;
                Iterator it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (C24750yX.areEqual(((C26095CRo) next2).A01, obj)) {
                        break;
                    }
                }
                C26095CRo c26095CRo2 = (C26095CRo) next2;
                Aw1 aw12 = c26095CRo2 != null ? c26095CRo2.A00 : null;
                if (aw1 != null && aw12 != null) {
                    C24750yX.A0G(htzA0G, 0);
                    String strA0H = htzA0G.A0H();
                    Integer[] numArrA00 = C0RG.A00(3);
                    int length = numArrA00.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            num = numArrA00[i];
                            switch (num.intValue()) {
                                case 1:
                                    str2 = "SCALE_AND_RESIZE";
                                    break;
                                case 2:
                                    str2 = "RESIZE";
                                    break;
                                default:
                                    str2 = "SCALE";
                                    break;
                            }
                            if (!str2.equalsIgnoreCase(strA0H)) {
                                i++;
                            }
                        } else {
                            num = C0RG.A0C;
                        }
                    }
                    String strA0F = htzA0G.A0F();
                    Integer[] numArrA002 = C0RG.A00(2);
                    int length2 = numArrA002.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            num2 = numArrA002[i2];
                            if (!(1 - num2.intValue() != 0 ? "NONE" : "CROSSFADE").equalsIgnoreCase(strA0F)) {
                                i2++;
                            }
                        } else {
                            num2 = C0RG.A00;
                        }
                    }
                    OfFloat = new C37016HhB();
                    OfFloat.A01 = aw1;
                    OfFloat.A00 = aw12;
                    OfFloat.A06 = num;
                    OfFloat.A05 = num2;
                    C118825ig c118825ig2 = aw12.A03;
                    OfFloat.A02 = c118825ig2;
                    OfFloat.A04 = aw1.A04;
                    OfFloat.A03 = aw12.A04;
                    aw12.setVisibility(4);
                    if (c118825ig2 != null && (str = (String) c118825ig2.A01.get(R.id._name_removed__res_0x7f0b025a)) != null && ((c40339JAiA00 = C36822Hdq.A00(str)) != null || (c40339JAiA00 = (C40339JAi) C36822Hdq.A02.get(str)) != null)) {
                        c40339JAiA00.A02(new C56252Rz4(OfFloat, 48));
                    }
                    int iIntValue = OfFloat.A06.intValue();
                    if (iIntValue == 0) {
                        fArr = new float[]{0.0f, 1.0f};
                    } else {
                        if (iIntValue != 1 && iIntValue != 2) {
                            throw C18N.A16();
                        }
                        fArr = new float[]{1.0f};
                    }
                    OfFloat.setFloatValues(fArr);
                    OfFloat.addListener(new C36896Hf6((Object) OfFloat, 4));
                    OfFloat.addUpdateListener(new C36458HTw((Object) OfFloat, 1));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    OfFloat.setDuration((long) (htzA0G.Ap7(35, 0.0f) * C36952Hg2.A00));
                    TimeInterpolator timeInterpolator = (TimeInterpolator) HTZ.A01(htzA0G, 36);
                    if (timeInterpolator != null) {
                        OfFloat.setInterpolator(timeInterpolator);
                    }
                }
            }
        }
        return OfFloat;
    }

    public static Intent A03(Context context) {
        C37931kS c37931kS = (C37931kS) C273318u.A05(context, 16682);
        NM3 nm3 = (NM3) AbstractC272018e.A05(132364);
        c37931kS.A0A(false);
        nm3.A04("company_identity_switcher_add_new");
        return AccountLoginActivity.A1B(context, "company_identity_switcher_entry_point");
    }

    @NeverInline
    public static Pair A04(HYD hyd) {
        HTZ htz = hyd.A02;
        HTZ htz2 = (HTZ) HTZ.A01(htz, 35);
        if (htz2 != null) {
            return AbstractC36435HSq.A0e(htz, new HYD(null, hyd.A01, htz2, hyd.A03));
        }
        throw AnonymousClass001.A0P("Null content for BottomSheet");
    }

    @NeverInline
    public static FragmentActivity A05(Object obj) {
        return ((LD7) obj).A01.requireActivity();
    }

    public static final LN6 A06(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        float fA02;
        float fA022;
        Integer num;
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            return null;
        }
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 0);
        List list = c44871L9k.A00;
        InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 1);
        Object objA02 = c44871L9k.A02(2);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA02;
        String strA2O = A2O(c44871L9k, 3);
        Object objA022 = c44871L9k.A02(4);
        C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Number");
        float fA00 = C18N.A00(objA022);
        TimeInterpolator timeInterpolator = (TimeInterpolator) list.get(5);
        try {
            C24750yX.A0G(str, 0);
            if (str.endsWith("%")) {
                fA02 = AbstractC22737Aql.A01(str);
                fA022 = AbstractC22737Aql.A01(strA2O);
                num = C0RG.A00;
            } else {
                fA02 = AbstractC22737Aql.A02(str);
                fA022 = AbstractC22737Aql.A02(strA2O);
                num = C0RG.A01;
            }
            C24750yX.A0G(num, 1);
            LN6 ln6 = new LN6();
            ln6.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ln6.setFloatValues(fA02, fA022);
            ln6.setDuration((long) (fA00 * C36952Hg2.A00));
            ln6.setInterpolator(timeInterpolator);
            ln6.addUpdateListener(new LF5(interfaceC44543KyPA00, c36624HaZ, 2));
            if (interfaceC44543KyPA0K == null) {
                return ln6;
            }
            C36952Hg2.A05(ln6, c118825ig, c36624HaZ, interfaceC44543KyPA0K);
            return ln6;
        } catch (C39712Ith e) {
            throw AnonymousClass002.A05(e, "Could not parse start and end values. ", AnonymousClass001.A0k());
        }
    }

    public static final C37007Hgw A07(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            return null;
        }
        Object objA00 = c44871L9k.A00();
        C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.Number");
        int iA01 = AnonymousClass001.A01(objA00);
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type android.animation.Animator");
        Animator animator = (Animator) objA01;
        C24750yX.A0G(animator, 2);
        C37007Hgw c37007Hgw = new C37007Hgw();
        HYL.A08(animator, c118825ig);
        c37007Hgw.A03 = animator;
        c37007Hgw.A02 = C36952Hg2.A01(animator);
        c37007Hgw.A00 = iA01;
        if (iA01 > 0 || iA01 == -1) {
            animator.addListener(new C37013Hh8(c37007Hgw, iA01));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37007Hgw;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final MGK A08(String str) {
        C24750yX.A0G(str, 0);
        String strA0t = AbstractC93754aD.A0t(str);
        switch (strA0t.hashCode()) {
            case -1348905847:
                if (strA0t.equals("DISMISSED")) {
                    return MGK.A05;
                }
                break;
            case 1951623110:
                if (strA0t.equals("BACKED")) {
                    return MGK.A03;
                }
                break;
            case 1967871671:
                if (strA0t.equals("APPROVED")) {
                    return MGK.A02;
                }
                break;
            case 2012901275:
                if (strA0t.equals("DENIED")) {
                    return MGK.A04;
                }
                break;
        }
        throw C18O.A0W("Unknown experience outcome ", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C167227rv A09(C131276Fw c131276Fw, C118825ig c118825ig, HTZ htz) {
        PlayerOrigin playerOriginA00;
        C24750yX.A0I(c131276Fw, htz);
        String strA0E = htz.A0E();
        if (strA0E == null) {
            throw AnonymousClass001.A0P("Media id should not be null");
        }
        if (c118825ig != null) {
            Object obj = c118825ig.A01.get(R.id._name_removed__res_0x7f0b1845);
            if (!PlayerOrigin.class.isInstance(obj)) {
                obj = null;
            }
            playerOriginA00 = (PlayerOrigin) obj;
            if (playerOriginA00 == null || htz.A0G() != null) {
                playerOriginA00 = C7Zh.A00(htz.A0G(), htz.A0H());
            }
        }
        return c131276Fw.A07(playerOriginA00, strA0E);
    }

    @NeverInline
    @Deprecated(message = "Just use environment.bloksContext", replaceWith = @ReplaceWith(expression = "environment.bloksContext", imports = {}))
    public static final C118825ig A0A(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        List list = c44871L9k.A00;
        if (i < list.size()) {
            Object obj = list.get(i);
            if (obj instanceof C118825ig) {
                return (C118825ig) obj;
            }
        }
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw C18N.A0j();
        }
        return c118825ig;
    }

    public static final HYD A0B(C36624HaZ c36624HaZ, C40830JUh c40830JUh, Map map, boolean z, boolean z2) {
        Map mapA0E;
        Collection collection = c40830JUh.A06;
        if (collection == null) {
            collection = C17700kr.A00;
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(collection);
        List<String> list = c40830JUh.A0F;
        if (list != null) {
            for (String str : list) {
                Object obj = AbstractC36699Hbm.A00(c36624HaZ).A08.get(str);
                if (obj == null) {
                    throw AbstractC10760Rg.A04(AbstractC10760Rg.A0k("Data Manifest for referenced internal variable id ", str, " not found! "), "\n\nYou are running parseEmbedded without the parent Bloks Context needed to process the data manifests. If you are implementing a new feature, check to makesure you're not calling evaluateWithoutTreeDANGEROUSLY on your signature. Otherwise, this is an infra error that you should post in the Bloks Q&A group about.");
                }
                arrayListA0v.add(obj);
            }
        }
        List<String> list2 = c40830JUh.A0B;
        if (list2 != null) {
            for (String str2 : list2) {
                Map mapSingletonMap = Collections.singletonMap("initial", AbstractC36699Hbm.A02(c36624HaZ, str2, true));
                C36526HXd c36526HXd = new C36526HXd();
                c36526HXd.A00 = false;
                c36526HXd.A01 = str2;
                c36526HXd.A02 = "ls";
                c36526HXd.A03 = mapSingletonMap;
                c36526HXd.A00 = false;
                arrayListA0v.add(c36526HXd);
            }
        }
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entry = (Map.Entry) itA12.next();
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                List list3 = c36624HaZ.A0D;
                String strA01 = LDS.A01(C0RG.A00, str3, list3, list3.size());
                Map mapSingletonMap2 = Collections.singletonMap("initial", value);
                C36526HXd c36526HXd2 = new C36526HXd();
                c36526HXd2.A00 = false;
                c36526HXd2.A01 = strA01;
                c36526HXd2.A02 = "ls";
                c36526HXd2.A03 = mapSingletonMap2;
                c36526HXd2.A00 = false;
                arrayListA0v.add(c36526HXd2);
            }
        }
        List<C40748JQs> list4 = c40830JUh.A07;
        if (list4 != null) {
            mapA0E = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list4));
            for (C40748JQs c40748JQs : list4) {
                mapA0E.put(c40748JQs.A01, c40748JQs);
            }
        } else {
            mapA0E = C05A.A0E();
        }
        HashMap map2 = new HashMap(mapA0E);
        List<String> list5 = c40830JUh.A0A;
        if (list5 != null) {
            for (String str4 : list5) {
                map2.put(str4, A0H(c36624HaZ, str4));
            }
        }
        HTZ htzA00 = c40830JUh.A00;
        if (z && htzA00 != null) {
            htzA00 = AbstractC36696Hbj.A00(null, new C36900HfA(htzA00, z2 ? c36624HaZ.A0D : null), htzA00);
        }
        HYE hyeA00 = c40830JUh.A02;
        List list6 = c40830JUh.A09;
        List list7 = c40830JUh.A05;
        List list8 = c40830JUh.A08;
        Map map3 = c40830JUh.A0H;
        List list9 = c40830JUh.A0G;
        C40749JQt c40749JQt = c40830JUh.A01;
        String str5 = c40749JQt != null ? c40749JQt.A00 : null;
        if (list7 == null) {
            list7 = Collections.EMPTY_LIST;
        }
        if (list8 == null) {
            list8 = Collections.EMPTY_LIST;
        }
        if (hyeA00 == null) {
            hyeA00 = HYO.A00(Collections.EMPTY_MAP);
        }
        if (list6 == null) {
            list6 = Collections.EMPTY_LIST;
        }
        return new HYD(null, htzA00, hyeA00, str5, arrayListA0v, list7, list8, list6, list9, map2, map3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final JSH A0C(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        C39345InS c39345InS;
        Object objA00 = c44871L9k.A00();
        C24750yX.A0C(objA00);
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        Map map = (Map) objA01;
        String strA2P = A2P(c44871L9k, 2);
        if (objA00 instanceof String) {
            HYN hynA00 = AbstractC36699Hbm.A00(c36624HaZ);
            if (!hynA00.A06.containsKey(objA00) && !hynA00.A05.containsKey(objA00)) {
                throw C18O.A0S("Template with id ", (String) objA00, " not found");
            }
            String str = (String) objA00;
            List list = c36624HaZ.A0D;
            C24750yX.A0B(list);
            C24750yX.A0G(str, 1);
            C18O.A1L(map, 2, strA2P);
            C39344InR c39344InR = new C39344InR(strA2P, list, map);
            c39344InR.A00 = str;
            c39345InS = c39344InR;
        } else {
            if (!(objA00 instanceof Number)) {
                if (!(objA00 instanceof HYD)) {
                    throw AnonymousClass002.A05(objA00, "Invalid templateId type - ", AnonymousClass001.A0k());
                }
                List list2 = c36624HaZ.A0D;
                C24750yX.A0B(list2);
                return new C39346InT((HYD) objA00, strA2P, list2, map);
            }
            Number number = (Number) objA00;
            List list3 = c36624HaZ.A0D;
            C24750yX.A0B(list3);
            C24750yX.A0G(number, 1);
            C18O.A1L(map, 2, strA2P);
            C39345InS c39345InS2 = new C39345InS(strA2P, list3, map);
            c39345InS2.A00 = number;
            c39345InS = c39345InS2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39345InS;
    }

    public static HTZ A0D(C118825ig c118825ig, C36624HaZ c36624HaZ, HTZ htz) {
        HYP hypA04 = HYL.A04(c118825ig);
        if (HYL.A0A(c118825ig)) {
            return AbstractC36696Hbj.A00(null, new C39356Ind(hypA04.A0D, htz), htz);
        }
        HYN hynA06 = c36624HaZ.A04;
        if (hynA06 == null) {
            hynA06 = hypA04.A06();
        }
        C36651Hb0 c36651Hb0A00 = C36613HaO.A00(c118825ig, hynA06, null, htz, C36704Hbr.A00);
        if (!c36651Hb0A00.A04.isEmpty()) {
            AbstractC36971HgL.A02("BloksBind", "Undefined Behavior: BloksBind::evaluate() returned controller binding operations");
        }
        return c36651Hb0A00.A01;
    }

    public static final HTZ A0E(C118825ig c118825ig, String str) {
        HTZ htzA00;
        HTZ htz;
        HTZ htz2;
        C24750yX.A0I(c118825ig, str);
        HYP hypA04 = HYL.A04(c118825ig);
        C24750yX.A0C(hypA04);
        C36941Hfr c36941Hfr = new C36941Hfr(str);
        if ((HYL.A0A(c118825ig) && (htz2 = hypA04.A06) != null && (htzA00 = AbstractC36967HgH.A01(htz2, new KK3(c36941Hfr), 3)) != null) || (htzA00 = AbstractC36967HgH.A00(hypA04, c36941Hfr)) != null) {
            return htzA00;
        }
        if (hypA04.A0O) {
            AbstractC36971HgL.A02("BloksTreeManager", "Trying to access a tree on a destroyed BloksTreeManager");
        }
        C2IO.A02(AbstractC36434HSp.A00(16));
        HTZ htzA01 = AbstractC36967HgH.A01(HYP.A01(hypA04, hypA04.A0I), c36941Hfr, 2);
        if (hypA04.A07 != null) {
            htz = hypA04.A06;
        } else {
            C36651Hb0 c36651Hb0 = hypA04.A05;
            htz = c36651Hb0 != null ? c36651Hb0.A01 : null;
        }
        AbstractC36971HgL.A02("BloksModelFinder", AbstractC93744aC.A0v("Found node %s in unbound tree but not in bound tree %s", Arrays.copyOf(new Object[]{str, htz}, 2)));
        return htzA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HTZ A0F(HTZ htz) {
        List listEmptyList;
        if (LFN.A07(htz)) {
            Object objA01 = HTZ.A01(htz, 42);
            listEmptyList = objA01 instanceof List ? (List) objA01 : Collections.emptyList();
        }
        return LFN.A01(listEmptyList, 15932);
    }

    @NeverInline
    public static HTZ A0G(C44871L9k c44871L9k, int i) {
        Object objA02 = c44871L9k.A02(i);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        return (HTZ) objA02;
    }

    @NeverInline
    public static C40748JQs A0H(C36624HaZ c36624HaZ, String str) {
        C40748JQs c40748JQs = (C40748JQs) AbstractC36699Hbm.A00(c36624HaZ).A05.get(str);
        if (c40748JQs != null) {
            return c40748JQs;
        }
        throw AbstractC10760Rg.A04(AbstractC10760Rg.A0k("Payload for referenced embedded payload id ", str, " not found!"), "\n\nYou are running parseEmbedded without the parent Bloks Context needed to process the data manifests. If you are implementing a new feature, check to makesure you're not calling evaluateWithoutTreeDANGEROUSLY on your signature. Otherwise, this is an infra error that you should post in the Bloks Q&A group about.");
    }

    public static final C46919MWh A0I(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        CharSequence charSequenceA01;
        Object objA00 = c44871L9k.A00();
        C24750yX.A0K(objA00, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz = (HTZ) objA00;
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw C18N.A0j();
        }
        Object objA06 = HYL.A06(htz, c118825ig);
        String str = "";
        if (objA06 instanceof OXH) {
            charSequenceA01 = ((OXH) objA06).BIT(htz);
            if (charSequenceA01 != null) {
            }
            C46919MWh c46919MWh = new C46919MWh();
            c46919MWh.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46919MWh;
        }
        if (!(objA06 instanceof C36894Hf4)) {
            return null;
        }
        charSequenceA01 = ((C36894Hf4) objA06).A01();
        String string = charSequenceA01.toString();
        if (string != null) {
            str = string;
        }
        C46919MWh c46919MWh2 = new C46919MWh();
        c46919MWh2.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46919MWh2;
    }

    @NeverInline
    public static InterfaceC44543KyP A0J(C44871L9k c44871L9k) {
        InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A01()).A00;
        C24750yX.A0C(interfaceC44543KyP);
        return interfaceC44543KyP;
    }

    @NeverInline
    public static InterfaceC44543KyP A0K(List list, int i) {
        return LDQ.A01(list.get(i));
    }

    public static final MVI A0L(C118825ig c118825ig, C36624HaZ c36624HaZ, HTZ htz) {
        SparseArray sparseArrayA0f;
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (htz == null) {
            return null;
        }
        String string = htz.getString(46);
        if (string != null) {
            sparseArrayA0f = AbstractC36435HSq.A0f();
            sparseArrayA0f.append(R.id._name_removed__res_0x7f0b167f, string);
        } else {
            sparseArrayA0f = null;
        }
        HTZ htzB0l = htz.B0l(48);
        if (htzB0l != null) {
            String strA0G = htzB0l.A0G();
            numValueOf = null;
            if (strA0G != null && strA0G.length() != 0) {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor(strA0G));
                } catch (IllegalArgumentException unused) {
                }
            }
            String strA0E = htzB0l.A0E();
            numValueOf2 = null;
            if (strA0E != null && strA0E.length() != 0) {
                try {
                    numValueOf2 = Integer.valueOf(Color.parseColor(strA0E));
                } catch (IllegalArgumentException unused2) {
                }
            }
        } else {
            numValueOf = null;
        }
        String strA2M = A2M(htz, "");
        DialogInterfaceOnClickListenerC48741NQe dialogInterfaceOnClickListenerC48741NQe = new DialogInterfaceOnClickListenerC48741NQe(0, htz, c36624HaZ, c118825ig);
        String strA11 = AbstractC22357AkI.A11(htz, "default", 40);
        MVI mvi = new MVI();
        mvi.A02 = strA2M;
        mvi.A00 = dialogInterfaceOnClickListenerC48741NQe;
        mvi.A05 = strA11;
        mvi.A01 = sparseArrayA0f;
        mvi.A03 = numValueOf;
        mvi.A04 = numValueOf2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mvi;
    }

    public static MVI A0M(C118825ig c118825ig, C36624HaZ c36624HaZ, HTZ htz, int i) {
        return A0L(c118825ig, c36624HaZ, htz.B0l(i));
    }

    public static final Boolean A0N(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Context context;
        InterfaceC44543KyP interfaceC44543KyPA0A;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        C44961LEk c44961LEkA00;
        String str;
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null || (context = c118825ig.A00) == null) {
            return false;
        }
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz = (HTZ) objA02;
        if (16950 != htz.A05) {
            C18960nH.A0E("BKBloksActionCaaPasskeyCreatePasskeyImpl", "Invalid options");
        } else {
            InterfaceC44543KyP interfaceC44543KyPA0C = htz.A0C();
            if (interfaceC44543KyPA0C != null && (interfaceC44543KyPA0A = htz.A0A()) != null && (interfaceC44543KyPAnO = htz.AnO(45)) != null) {
                String string = htz.getString(43);
                if (string == null) {
                    string = "{}";
                }
                JSONObject jSONObjectA18 = C18N.A18(string);
                String string2 = htz.getString(50);
                if (string2 == null || (c44961LEkA00 = AbstractC44960LEj.A00(string2)) == null) {
                    c44961LEkA00 = PasskeyService.A08;
                }
                C24750yX.A0G(c44961LEkA00, 1);
                C46090Lpv c46090Lpv = new C46090Lpv();
                c46090Lpv.A00 = c44961LEkA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA0F = htz.A0F();
                if ((strA0F != null || (jSONObjectA18.has("rp") && (strA0F = jSONObjectA18.getJSONObject("rp").getString("id")) != null)) && strA0F.length() != 0) {
                    String strA0E = htz.A0E();
                    if ((strA0E == null && (strA0E = jSONObjectA18.optString("challenge")) == null) || strA0E.length() == 0) {
                        str = "challenge";
                    } else {
                        String strA0I = htz.A0I();
                        if (strA0I == null || strA0I.length() == 0) {
                            str = "userid";
                        } else {
                            String string3 = htz.getString(42);
                            if (string3 != null && string3.length() != 0) {
                                boolean z = htz.getBoolean(44, false);
                                boolean z2 = htz.getBoolean(49, false);
                                C44961LEk c44961LEk = PasskeyService.A08;
                                PasskeyService passkeyService = new PasskeyService(context, c36624HaZ, interfaceC44543KyPA0C, interfaceC44543KyPA0A, interfaceC44543KyPAnO, htz.AnO(48), AbstractC93754aD.A0y(C0RG.A01.intValue() != 0 ? "prefer_immediately_available_credentials" : "device_key_signature", Boolean.valueOf(z2), AbstractC22357AkI.A13(C0RG.A00.intValue() != 0 ? "prefer_immediately_available_credentials" : "device_key_signature", z)));
                                C30382EKp c30382EKp = new C30382EKp(passkeyService, context, new OP9(passkeyService, c46090Lpv, htz, strA0F, strA0I, string3, 0, z2), strA0E, 1, false);
                                MutableLiveData mutableLiveData = new NE0(context).A03;
                                AbstractC42681u7.A02(null, null, new C22390Akq(new C48897Nct(c30382EKp, mutableLiveData, 0), mutableLiveData, null, 0), AbstractC43061un.A01(AbstractC43031uk.A05(false)), 3);
                                return null;
                            }
                            str = "username";
                        }
                    }
                } else {
                    str = "rpid";
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append('\'');
                sbA0k.append(str);
                AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA0A, AnonymousClass001.A0e("' parameter is missing", sbA0k));
                return null;
            }
        }
        return null;
    }

    public static final Float A0O(Object obj, int i) throws NumberFormatException {
        String str = (String) obj;
        if (str != null) {
            try {
                C22960AuX c22960AuXA0A = AbstractC22737Aql.A0A(str);
                float f = c22960AuXA0A.A00;
                int iIntValue = c22960AuXA0A.A01.intValue();
                if (iIntValue == 0) {
                    return Float.valueOf(f);
                }
                if (iIntValue == 1) {
                    return Float.valueOf((f * i) / 100.0f);
                }
            } catch (C39712Ith unused) {
                AbstractC36971HgL.A02("AvatarexpressionsTransformAvatarExpressionsInteractiveContainerChild", AbstractC10760Rg.A0Z(AbstractC22351AkC.A00(MapboxConstants.ANIMATION_DURATION), str));
                return null;
            }
        }
        return null;
    }

    public static Integer A0P(String str) {
        if (str.equals("LOCATION_PRECISE")) {
            return C0RG.A00;
        }
        if (str.equals("LOCATION_IMPRECISE")) {
            return C0RG.A01;
        }
        if (str.equals("PHOTO_READ")) {
            return C0RG.A0C;
        }
        if (str.equals("PHOTO_WRITE")) {
            return C0RG.A0N;
        }
        if (str.equals("PHOTO_READ_WRITE")) {
            return C0RG.A0Y;
        }
        if (str.equals("STORAGE_READ")) {
            return C0RG.A0j;
        }
        if (str.equals("STORAGE_WRITE")) {
            return C0RG.A0u;
        }
        if (str.equals("STORAGE_READ_WRITE")) {
            return C0RG.A15;
        }
        if (str.equals("CONTACTS_READ_WRITE")) {
            return C0RG.A1G;
        }
        if (str.equals("UNSPECIFIED")) {
            return C0RG.A1O;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static Integer A0Q(String str) {
        if (str.equals("LOCATION_FOREGROUND")) {
            return C0RG.A00;
        }
        if (str.equals("LOCATION_BACKGROUND")) {
            return C0RG.A01;
        }
        if (str.equals("PHOTO_STORAGE")) {
            return C0RG.A0C;
        }
        if (str.equals("CAMERA")) {
            return C0RG.A0N;
        }
        if (str.equals("CONTACT")) {
            return C0RG.A0Y;
        }
        if (str.equals("MICROPHONE")) {
            return C0RG.A0j;
        }
        if (str.equals("ADS_TRACKING")) {
            return C0RG.A0u;
        }
        if (str.equals("CALENDAR")) {
            return C0RG.A15;
        }
        if (str.equals("NOTIFICATION")) {
            return C0RG.A1G;
        }
        if (str.equals("LOCAL_NETWORK")) {
            return C0RG.A1O;
        }
        throw AnonymousClass001.A0L(str);
    }

    @NeverInline
    public static final Object A0R() {
        C47995Mrl c47995Mrl = (C47995Mrl) AbstractC48598NBo.A01.getValue();
        C24750yX.A0C(c47995Mrl);
        MutableLiveData mutableLiveData = c47995Mrl.A00;
        MZD mzd = new MZD();
        mzd.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mutableLiveData.setValue(mzd);
        return null;
    }

    @NeverInline
    public static final Object A0S() {
        AbstractC36448HTg abstractC36448HTg = (AbstractC36448HTg) C272118f.A01(67689);
        MGE mge = MGE.A03;
        C180748eo c180748eo = new C180748eo();
        c180748eo.A00 = mge;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC36448HTg.A04(c180748eo);
        return null;
    }

    @NeverInline
    public static final Object A0T() {
        AbstractC36448HTg abstractC36448HTg = (AbstractC36448HTg) C272118f.A01(67689);
        MGE mge = MGE.A02;
        C180748eo c180748eo = new C180748eo();
        c180748eo.A00 = mge;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC36448HTg.A04(c180748eo);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:587:0x077c A[Catch: all -> 0x0819, TryCatch #1 {all -> 0x0819, blocks: (B:330:0x0005, B:332:0x000b, B:334:0x0013, B:585:0x0777, B:586:0x077b, B:336:0x001e, B:337:0x0021, B:338:0x0027, B:342:0x0040, B:344:0x0045, B:346:0x0059, B:347:0x005e, B:349:0x0067, B:351:0x006d, B:353:0x0074, B:355:0x0084, B:357:0x008a, B:358:0x009b, B:359:0x00a3, B:360:0x00ab, B:361:0x00b1, B:362:0x00b9, B:364:0x00c5, B:366:0x00cd, B:373:0x00f6, B:374:0x00fb, B:367:0x00dc, B:369:0x00e8, B:371:0x00f0, B:376:0x0102, B:377:0x0110, B:379:0x011b, B:381:0x0123, B:382:0x012a, B:384:0x0136, B:385:0x013c, B:387:0x0140, B:389:0x0144, B:391:0x014a, B:394:0x015c, B:395:0x0162, B:398:0x017a, B:399:0x0180, B:401:0x018c, B:403:0x0192, B:404:0x019a, B:406:0x01a7, B:408:0x01ab, B:409:0x01b1, B:411:0x01b5, B:413:0x01bb, B:415:0x01d2, B:417:0x01ee, B:419:0x01f9, B:420:0x0212, B:422:0x021f, B:424:0x0223, B:426:0x022b, B:430:0x0235, B:431:0x023a, B:432:0x023f, B:434:0x025d, B:435:0x0264, B:437:0x0268, B:438:0x02a6, B:440:0x02ae, B:441:0x02b4, B:443:0x02d7, B:444:0x02d9, B:446:0x02e0, B:448:0x0317, B:449:0x033c, B:451:0x0345, B:452:0x034e, B:453:0x0356, B:455:0x0366, B:457:0x0373, B:459:0x0379, B:461:0x0381, B:466:0x0398, B:467:0x03a1, B:469:0x03b8, B:471:0x03c3, B:472:0x03da, B:473:0x0416, B:475:0x041e, B:477:0x0426, B:478:0x0449, B:479:0x0482, B:481:0x0488, B:483:0x0490, B:484:0x0494, B:485:0x049a, B:486:0x04a0, B:487:0x04a6, B:488:0x04ac, B:489:0x04b2, B:490:0x04b8, B:491:0x04be, B:492:0x04c4, B:493:0x04ce, B:495:0x04d2, B:496:0x04d4, B:497:0x04f9, B:499:0x04ff, B:502:0x0509, B:504:0x050f, B:506:0x051b, B:508:0x0542, B:509:0x0553, B:510:0x0577, B:515:0x05bc, B:518:0x05c0, B:520:0x05c3, B:521:0x05de, B:522:0x05e2, B:524:0x05ef, B:528:0x05f8, B:529:0x05fe, B:530:0x0601, B:532:0x060c, B:533:0x063c, B:535:0x0642, B:537:0x064a, B:539:0x064e, B:541:0x0652, B:542:0x0654, B:544:0x065a, B:546:0x0660, B:548:0x0666, B:550:0x0675, B:551:0x0683, B:553:0x06b3, B:559:0x06c5, B:561:0x06da, B:565:0x06ed, B:567:0x06f5, B:569:0x06ff, B:571:0x0703, B:574:0x070f, B:578:0x0723, B:580:0x072b, B:581:0x072d, B:583:0x0731, B:584:0x076a, B:587:0x077c, B:564:0x06e8, B:588:0x0789, B:589:0x078f, B:591:0x07ab, B:592:0x07b2, B:594:0x07b6, B:595:0x07ca, B:597:0x07d0, B:599:0x07dc, B:600:0x07e0, B:602:0x07e6, B:511:0x0578, B:513:0x05ac, B:514:0x05b5), top: B:620:0x0002, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:605:0x080c A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0U(int i, C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i2, LBM lbm) {
        String id;
        Map mapA0E;
        LBY lbyA01;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        Uri uriA04;
        ActivityInfo activityInfo;
        ApplicationInfo applicationInfo;
        FbUserSession fbUserSession;
        Vibrator vibrator;
        long j;
        int i3;
        Context context;
        Activity activityA00;
        Window window;
        FbUserSession fbUserSession2;
        Context context2;
        Configuration configuration;
        Context context3;
        ContentResolver contentResolver;
        View viewA05;
        boolean z;
        boolean z2;
        View viewA052;
        Boolean boolValueOf;
        View viewA053;
        boolean zBc3;
        try {
            switch (i2) {
                case 16186:
                case 17293:
                case 17294:
                case 17295:
                case 17303:
                case 17311:
                case 17317:
                case 17323:
                case 17331:
                case 17335:
                case 17350:
                case 17351:
                case 17356:
                case 17359:
                case 17360:
                case 17370:
                case 17385:
                case 17386:
                case 17408:
                case 17426:
                case 17438:
                case 17441:
                case 17449:
                case 17450:
                case 17486:
                case 17491:
                case 17492:
                case 17494:
                case 17495:
                case 17496:
                case 17498:
                case 17510:
                case 17511:
                case 17514:
                case 17515:
                case 17517:
                case 17518:
                case 17519:
                case 17520:
                case 17522:
                case 17523:
                case 17525:
                case 17526:
                case 17527:
                case 17528:
                case 17531:
                case 17532:
                case 17533:
                case 17534:
                case 17535:
                case 17536:
                case 17537:
                case 17539:
                case 17540:
                case 17541:
                case 17543:
                case 17544:
                case 17545:
                case 17546:
                case 17547:
                case 17548:
                case 17550:
                case 17551:
                case 17553:
                case 17554:
                case 17555:
                case 17559:
                case 17560:
                case 17571:
                case 17573:
                case 17575:
                case 17581:
                case 17589:
                case 17590:
                case 17601:
                case 17602:
                case 17605:
                case 17606:
                case 17612:
                case 17614:
                case 17628:
                case 17629:
                case 17639:
                case 17640:
                case 17654:
                case 17655:
                case 17659:
                case 17665:
                case 17666:
                case 17667:
                case 17669:
                case 17675:
                case 17676:
                case 17677:
                case 17679:
                case 17680:
                case 17689:
                case 17692:
                case 17693:
                case 17696:
                case 17702:
                case 17705:
                case 17707:
                case 17708:
                case 17710:
                case 17712:
                case 17716:
                case 17717:
                case 17718:
                case 17719:
                case 17720:
                case 17722:
                case 17725:
                case 17728:
                case 17729:
                case 17730:
                case 17732:
                case 17734:
                case 17739:
                case 17741:
                case 17744:
                case 17748:
                case 17749:
                case 17750:
                case 17751:
                case 17753:
                case 17754:
                case 17758:
                case 17759:
                case 17761:
                case 17764:
                case 17765:
                case 17768:
                case 17769:
                case 17771:
                case 17773:
                case 17774:
                case 17776:
                case 17783:
                case 17786:
                case 17787:
                case 17789:
                case 17791:
                case 17792:
                case 17794:
                case 17799:
                case 17804:
                case 17813:
                case 17828:
                case 17830:
                case 17832:
                case 17835:
                case 17836:
                case 17841:
                case 17842:
                case 17846:
                case 17857:
                case 17858:
                case 17859:
                case 17860:
                case 17864:
                case 17865:
                case 17866:
                case 17872:
                case 17891:
                case 17892:
                case 17896:
                case 17898:
                case 17902:
                case 17909:
                case 17923:
                case 17924:
                case 17925:
                case 17927:
                case 17937:
                case 17938:
                case 17940:
                case 17948:
                case 17959:
                case 17960:
                case 17967:
                case 17974:
                case 17975:
                case 17978:
                case 17980:
                case 17982:
                case 17985:
                case 17986:
                case 17993:
                case 17995:
                case 17998:
                case 18001:
                case 18004:
                case 18006:
                case 18008:
                case 18009:
                case 18010:
                case 18013:
                case 18014:
                case 18016:
                case 18021:
                case 18028:
                case 18029:
                case 18031:
                case 18033:
                case 18036:
                case 18037:
                case 18042:
                case 18046:
                case 18051:
                case 18056:
                case 18059:
                case 18064:
                case 18067:
                case 18069:
                case 18070:
                case 18077:
                case 18080:
                case 18083:
                case 18084:
                case 18087:
                case 18101:
                case 18103:
                case 18105:
                case 18127:
                case 18128:
                case 18129:
                case 18132:
                case 18134:
                case 18135:
                case 18136:
                case 18137:
                case 18139:
                case 18140:
                case 18143:
                case 18144:
                case 18145:
                case 18146:
                case 18148:
                case 18151:
                case 18170:
                case 18181:
                case 18182:
                case 18183:
                case 18184:
                case 18197:
                case 18198:
                case 18200:
                case 18201:
                case 18202:
                case 18211:
                case 18219:
                case 18225:
                case 18248:
                case 18282:
                case 18284:
                case 18285:
                case 18287:
                case 18290:
                case 18291:
                case 18294:
                case 18320:
                case 18325:
                case 18362:
                case 18374:
                case 18390:
                case 18438:
                case 18458:
                case 18459:
                case 18460:
                case 19143:
                case 19149:
                case 19151:
                case 19156:
                case 19157:
                case 19162:
                case 19171:
                case 19176:
                case 19185:
                case 19187:
                case 19190:
                case 19195:
                case 19196:
                case 19197:
                case 19200:
                case 19201:
                case 19202:
                case 19203:
                case 19211:
                case 19212:
                case 19216:
                case 19255:
                case 19509:
                case 19519:
                case 19528:
                case 19535:
                case 19538:
                case 19540:
                case 19541:
                case 19542:
                case 19543:
                case 19544:
                case 19545:
                case 19546:
                case 19587:
                case 19613:
                case 19616:
                case 19642:
                case 19643:
                case 19720:
                case 19729:
                case 19732:
                case 19738:
                case 19742:
                case 19761:
                case 19762:
                case 19763:
                case 19764:
                case 19765:
                case 19766:
                case 19767:
                case 19770:
                case 19772:
                case 19773:
                case 19780:
                case 19795:
                case 19868:
                case 19871:
                case 19876:
                case 19877:
                case 19878:
                case 19879:
                case 19894:
                case 19898:
                case 19904:
                case 19905:
                case 19907:
                case 19908:
                case 19909:
                case 19910:
                case 19911:
                case 19912:
                case 19916:
                case 19917:
                case 19920:
                case 19921:
                case 19944:
                case 19946:
                case 19949:
                case 19951:
                case 19954:
                case 19955:
                case 19956:
                case 19957:
                case 19958:
                case 19962:
                case 19965:
                case 19968:
                case 19969:
                case 19973:
                case 19975:
                case 19977:
                case 19978:
                case 19979:
                case 19980:
                case 19982:
                case 19985:
                case 19991:
                case 19992:
                case 19997:
                case 20012:
                case 20015:
                case 20029:
                case 20030:
                case 20042:
                case 20044:
                case 20046:
                case 20049:
                case 20052:
                case 20056:
                case 20059:
                case 20062:
                case 20065:
                case 20068:
                case 20071:
                case 20074:
                case 20086:
                case 20087:
                case 20088:
                case 20106:
                case 20108:
                case 20117:
                case 20121:
                case 20124:
                case 20127:
                case 20129:
                case 20130:
                case 20135:
                case 20136:
                case 20140:
                case 20143:
                case 20146:
                case 20169:
                case 20171:
                case 20173:
                case 20175:
                case 20198:
                case 20231:
                case 20233:
                case 20240:
                case 20241:
                case 20242:
                case 20243:
                case 20244:
                case 20247:
                case 20249:
                case 20256:
                case 20261:
                case 20278:
                case 20284:
                case 20285:
                case 20286:
                case 20287:
                case 20289:
                case 20290:
                case 20291:
                case 20292:
                case 20293:
                case 20294:
                case 20302:
                case 20303:
                case 20304:
                case 20305:
                case 20306:
                case 20310:
                case 20312:
                case 20314:
                case 20315:
                case 20316:
                case 20318:
                case 20319:
                case 20320:
                case 20322:
                case 20324:
                case 20326:
                case 20328:
                case 20329:
                case 20330:
                case 20331:
                case 20332:
                case 20333:
                case 20334:
                case 20336:
                case 20339:
                case 20340:
                case 20341:
                case 20354:
                case 20355:
                case 20361:
                case 20362:
                case 20363:
                case 20364:
                case 20366:
                case 20368:
                case 20369:
                case 20372:
                case 20373:
                case 20374:
                case 20375:
                case 20376:
                case 20378:
                case 20379:
                case 20380:
                case 20483:
                case 20484:
                case 20485:
                case 20487:
                case 20491:
                case 20492:
                case 20498:
                case 20499:
                case 20500:
                case 20628:
                case 20632:
                case 20637:
                case 20638:
                case 20642:
                case 20647:
                case 20649:
                case 20651:
                case 20680:
                case 20682:
                case 20684:
                case 20694:
                case 20772:
                case 20872:
                case 20874:
                case 20875:
                case 20884:
                case 20926:
                case 20934:
                case 22044:
                case 22045:
                case 22046:
                case 22048:
                case 22049:
                case 22051:
                case 22052:
                case 22053:
                case 22055:
                case 22056:
                case 22090:
                case 22094:
                case 22095:
                case 22096:
                case 22097:
                case 22099:
                case 22100:
                case 22108:
                case 22109:
                case 22237:
                case 22238:
                case 22239:
                case 22241:
                case 22242:
                case 22243:
                case 22245:
                case 22249:
                case 22341:
                case 22345:
                case 22373:
                case 22376:
                case 22377:
                case 22378:
                case 22540:
                case 22541:
                case 22545:
                case 22628:
                case 22629:
                case 22638:
                case 22654:
                case 22662:
                case 22664:
                case 22670:
                case 22743:
                case 22788:
                case 22823:
                case 22824:
                case 22847:
                case 22952:
                case 23044:
                case 23049:
                case 23123:
                case 23274:
                case 23275:
                case 23276:
                case 23277:
                case 23278:
                case 23332:
                case 23341:
                case 23410:
                case 23418:
                case 23446:
                case 23484:
                case 23533:
                case 23622:
                case 23699:
                case 23757:
                case 23830:
                    id = null;
                    switch (i2) {
                        case 16186:
                            Object obj = c44871L9k.A00.get(0);
                            C24750yX.A0C(obj);
                            String str = (String) obj;
                            AbstractC44953LDy.A01(c36624HaZ);
                            C8II c8ii = (C8II) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 65974);
                            InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 68165);
                            c8ii.A05(CLC.A02);
                            interfaceC22289Aj9.DAQ(11);
                            for (C208719vt c208719vt : c8ii.A0I) {
                                if (str == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                c208719vt.A00(str);
                            }
                            if (i == 0) {
                                if (zBc3) {
                                    return id;
                                }
                            }
                            return id;
                        case 17293:
                            id = A1M(c36624HaZ, c44871L9k);
                            return id;
                        case 17294:
                            id = A1N(c36624HaZ, c44871L9k);
                            return id;
                        case 17295:
                            id = NMx.A00(c36624HaZ, c44871L9k);
                            return id;
                        case 17303:
                            Object objA02 = c44871L9k.A02(0);
                            C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) objA02;
                            Object objA01 = c44871L9k.A01();
                            C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) objA01;
                            Object objA022 = c44871L9k.A02(2);
                            C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Number");
                            long jLongValue = ((Number) objA022).longValue();
                            HTZ htz = (HTZ) c44871L9k.A02(3);
                            C118825ig c118825ig = c36624HaZ.A03;
                            C36738HcQ c36738HcQ = c118825ig != null ? (C36738HcQ) c118825ig.A00(R.id._name_removed__res_0x7f0b0237) : null;
                            if (c118825ig == null || c36738HcQ == null) {
                                AbstractC36971HgL.A02("Failed to get query store", "BKBloksActionAsyncComponentCacheWriteImpl");
                            } else {
                                HYP hypA04 = HYL.A04(c118825ig);
                                C2IO.A02("Tree resources can only be read from the UI Thread");
                                C40750JQu c40750JQu = (C40750JQu) hypA04.A04.A03.get(str2);
                                if (c40750JQu == null) {
                                    AbstractC36971HgL.A02(AbstractC10760Rg.A0Z("Didn't find payload with id ", str2), "BKBloksActionAsyncComponentCacheWriteImpl");
                                } else {
                                    if (htz == null || (interfaceC44543KyPAnO = htz.AnO(42)) == null || (mapA0E = (Map) AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyPAnO)) == null) {
                                        mapA0E = C05A.A0E();
                                    }
                                    Pair pair = c40750JQu.A00;
                                    if (pair != null) {
                                        String str4 = (String) pair.first;
                                        C36935Hfl c36935Hfl = (C36935Hfl) pair.second;
                                        if (str4 == null || c36935Hfl == null) {
                                            AbstractC36971HgL.A02(AbstractC10760Rg.A0k("Stored payload for ", str2, " is null"), "BKBloksActionAsyncComponentCacheWriteImpl");
                                        } else {
                                            C36924Hfa c36924HfaA00 = AbstractC36937Hfn.A00(c36935Hfl, null);
                                            C36724HcC c36724HcC = c36738HcQ.A02;
                                            C24750yX.A0G(str3, 1);
                                            C36878Hen c36878Hen = new C36878Hen(jLongValue);
                                            if (((c36724HcC == null || (lbyA01 = c36724HcC.A00.A01(str3)) == null) ? null : lbyA01.A00) == C0RG.A01) {
                                                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Cannot write to cache for secure prepackaged query ", str3, '.'));
                                            }
                                            LEF lef = LEF.A03;
                                            C36876Hel c36876Hel = new C36876Hel(lef, c36878Hen, str3, mapA0E);
                                            LEE lee = new LEE(c36724HcC, ((AbstractC36875Hek) c36876Hel).A02, c36876Hel.A00);
                                            String strA01 = lee.A01();
                                            c36738HcQ.A06.A00(c36876Hel).A02(c36924HfaA00, lee, lef, c36878Hen, new C36926Hfc(str4, C17700kr.A00), null, C0RG.A00, null, true);
                                            C36738HcQ.A01(c36738HcQ, new C36890Hez(c36924HfaA00, new C39365Inm(), strA01, true));
                                        }
                                    }
                                }
                            }
                            return id;
                        case 17311:
                            id = NMo.A01(c36624HaZ, c44871L9k);
                            return id;
                        case 17317:
                            AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                            AbstractCollection abstractCollection = (AbstractCollection) c44871L9k.A02(0);
                            InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 1);
                            Context contextA0R = abstractC36523HXaA01.A00;
                            C271918d c271918dA00 = C271918d.A00(135);
                            if (contextA0R instanceof C5ER) {
                                contextA0R = AbstractC36435HSq.A0R(contextA0R);
                                C24750yX.A0C(contextA0R);
                            }
                            if (contextA0R instanceof Activity) {
                                C51q c51qA0C = ((C186188pa) c271918dA00.get()).A0C((Activity) contextA0R);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                Iterator it = abstractCollection.iterator();
                                while (it.hasNext()) {
                                    Object objA0h = AbstractC93744aC.A0h(AbstractC48588NBe.A00, C18P.A08(it));
                                    if (objA0h != null) {
                                        arrayListA0t.add(objA0h);
                                    }
                                }
                                if (!arrayListA0t.isEmpty()) {
                                    C6F3 c6f3 = new C6F3();
                                    c6f3.A00 = 0;
                                    c6f3.A01 = 1;
                                    c51qA0C.AHe(new RequestPermissionsConfig(c6f3), new M0n(1, interfaceC44543KyPA00, arrayListA0t, c36624HaZ), C18O.A1b(arrayListA0t, 0));
                                }
                            }
                            return id;
                        case 17323:
                            AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                            List list = c44871L9k.A00;
                            Object obj2 = list.get(0);
                            C24750yX.A0C(obj2);
                            String str5 = (String) obj2;
                            Object obj3 = list.get(1);
                            C24750yX.A0C(obj3);
                            String str6 = (String) obj3;
                            Uri uriA042 = null;
                            try {
                                uriA042 = C0C4.A04(str5);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            Intent intent = new Intent("android.intent.action.VIEW", uriA042);
                            int length = str6.length();
                            if (length != 0) {
                                try {
                                    uriA04 = C0C4.A04(str6);
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                }
                                String queryParameter = uriA04 != null ? uriA04.getQueryParameter("id") : null;
                                intent.setPackage(queryParameter);
                            }
                            Context context4 = abstractC36523HXaA012.A00;
                            Activity activityA002 = AbstractC460220k.A00(context4);
                            System.currentTimeMillis();
                            if (activityA002 != null) {
                                HashSet hashSetA05 = AbstractC23750vr.A05("com.facebook.katana", "com.facebook.wakizashi", "com.facebook.orca", "com.instagram.android", "com.oculus.twilight", "com.facebook.lite", "com.whatsapp", "com.facebook.stella", AnonymousClass000.A00(66));
                                List<ResolveInfo> listQueryIntentActivities = activityA002.getPackageManager().queryIntentActivities(intent, 65536);
                                ArrayList arrayListA0y = AbstractC22356AkH.A0y(listQueryIntentActivities);
                                Iterator<ResolveInfo> it2 = listQueryIntentActivities.iterator();
                                while (it2.hasNext()) {
                                    ResolveInfo next = it2.next();
                                    if (AbstractC12100Xa.A15(hashSetA05, (next == null || (activityInfo = next.activityInfo) == null || (applicationInfo = ((ComponentInfo) activityInfo).applicationInfo) == null) ? null : ((PackageItemInfo) applicationInfo).packageName)) {
                                        arrayListA0y.add(next);
                                    }
                                }
                                if (!arrayListA0y.isEmpty()) {
                                    C09a.A00().A0C().A0B(context4, intent);
                                } else if (length != 0) {
                                    AbstractC10200Or.A0B(context4, new Intent("android.intent.action.VIEW", C0C4.A04(str6)));
                                }
                            }
                            return id;
                        case 17331:
                            id = A0S();
                            return id;
                        case 17335:
                            id = A1Q(c36624HaZ, c44871L9k);
                            return id;
                        case 17350:
                            AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                            if (abstractC36523HXaA013 instanceof LD7) {
                                FragmentActivity fragmentActivityA05 = A05(abstractC36523HXaA013);
                                if (fragmentActivityA05 instanceof FbFragmentActivity) {
                                    Context context5 = abstractC36523HXaA013.A00;
                                    ((C186188pa) AbstractC272018e.A05(135)).A0C(fragmentActivityA05).AHf(new M0n(0, context5, c36624HaZ, c44871L9k), AbstractC105624xc.A00(context5, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}));
                                }
                            }
                            return id;
                        case 17351:
                            id = TimeZone.getDefault().getID();
                            return id;
                        case 17356:
                            Object objA023 = c44871L9k.A02(0);
                            C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Number");
                            long jLongValue2 = ((Number) objA023).longValue();
                            Object objA024 = c44871L9k.A02(1);
                            C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.String");
                            Object objA025 = c44871L9k.A02(2);
                            C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.String");
                            List list2 = c44871L9k.A00;
                            id = AbstractC26220CZc.A00((String) objA024, (String) objA025, (String) list2.get(3), (String) list2.get(5), jLongValue2);
                            return id;
                        case 17359:
                            Object objA026 = c44871L9k.A02(0);
                            C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) objA026;
                            C273418w c273418wA00 = C273518x.A00(65663);
                            C118825ig c118825ig2 = c36624HaZ.A03;
                            if (c118825ig2 != null && (fbUserSession = (FbUserSession) c118825ig2.A00(R.id._name_removed__res_0x7f0b026b)) != null) {
                                id = C273418w.A0B(c273418wA00).BMb(((C29071Hm) C1C7.A02(null, fbUserSession, 131496)).A00(str7));
                            }
                            return id;
                        case 17360:
                            id = ((L77) C272118f.A01(65777)).A08("android.permission.READ_EXTERNAL_STORAGE") ? "authorized" : "denied";
                            return id;
                        case 17370:
                            Object objA027 = c44871L9k.A02(0);
                            C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) objA027;
                            C118825ig c118825ig3 = c36624HaZ.A03;
                            if (c118825ig3 != null && (vibrator = (Vibrator) c118825ig3.A00.getSystemService("vibrator")) != null && vibrator.hasVibrator()) {
                                if (str8.equals("strong")) {
                                    j = 80;
                                    i3 = 255;
                                } else if (str8.equals("weak")) {
                                    j = 10;
                                    i3 = 47;
                                } else {
                                    j = 40;
                                    i3 = 143;
                                }
                                vibrator.vibrate(VibrationEffect.createOneShot(j, i3));
                            }
                            return id;
                        case 17385:
                            AbstractC36523HXa abstractC36523HXaA014 = AbstractC44953LDy.A01(c36624HaZ);
                            if (!(abstractC36523HXaA014 instanceof LD7)) {
                                throw AnonymousClass001.A0R("fragment activity is null for bk activity");
                            }
                            A05(abstractC36523HXaA014).setRequestedOrientation(1);
                            return id;
                        case 17386:
                            Object objA00 = c44871L9k.A00();
                            C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.String");
                            Object objA028 = c44871L9k.A02(1);
                            C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) objA028;
                            String strA0Z = AbstractC10760Rg.A0Z("BLOKS_", (String) objA00);
                            NBP nbp = NBP.A00;
                            C24750yX.A0G(strA0Z, 0);
                            C24750yX.A0G(str9, 1);
                            synchronized (nbp) {
                                try {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append('[');
                                    String str10 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                                    C24750yX.A0C(str10);
                                    sbA0k.append(str10);
                                    String strA0n = C18P.A0n("] ", str9, sbA0k);
                                    ConcurrentHashMap concurrentHashMap = NBP.A01;
                                    StringBuilder sb = (StringBuilder) concurrentHashMap.get(strA0Z);
                                    if (sb != null) {
                                        sb.append("\n");
                                        sb.append(strA0n);
                                    } else {
                                        concurrentHashMap.putIfAbsent(strA0Z, AnonymousClass001.A0o(strA0n));
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return id;
                        case 17408:
                            AbstractC36523HXa abstractC36523HXaA015 = AbstractC44953LDy.A01(c36624HaZ);
                            Object objA029 = c44871L9k.A02(2);
                            C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.String");
                            Context context6 = abstractC36523HXaA015.A00;
                            long j2 = Long.parseLong((String) objA029);
                            C273418w c273418wA01 = C273318u.A01(context6, 100072);
                            String str11 = ((ViewerContext) C273318u.A05(context6, 66264)).mUserId;
                            C24750yX.A0C(str11);
                            ThreadKey threadKeyA0N = ThreadKey.A0N(j2, Long.parseLong(str11));
                            if (abstractC36523HXaA015 instanceof LD7) {
                                LD7 ld7 = (LD7) abstractC36523HXaA015;
                                C0X0 c0x0 = ld7.A02;
                                Fragment fragment = ld7.A01;
                                LiveData liveDataAU7 = ((E9N) C272118f.A01(65894)).AU7(threadKeyA0N);
                                C34563Gba c34563Gba = new C34563Gba(0, c0x0, AbstractC93754aD.A0M(context6), c273418wA01, threadKeyA0N);
                                liveDataAU7.observe(fragment, c34563Gba);
                                liveDataAU7.removeObserver(c34563Gba);
                            }
                            return id;
                        case 17426:
                            Object objA0210 = c44871L9k.A02(0);
                            C24750yX.A0K(objA0210, "null cannot be cast to non-null type kotlin.String");
                            Intent intent2 = new Intent("android.intent.action.VIEW", C0C4.A04((String) objA0210));
                            C0FP c0fpA0A = C09a.A00().A0A();
                            C118825ig c118825ig4 = c36624HaZ.A03;
                            c0fpA0A.A0B(c118825ig4 != null ? c118825ig4.A00 : null, intent2);
                            return id;
                        case 17438:
                            AbstractC36523HXa abstractC36523HXaA016 = AbstractC44953LDy.A01(c36624HaZ);
                            if (abstractC36523HXaA016 instanceof LD7) {
                                id = A2E(c44871L9k, c36624HaZ, abstractC36523HXaA016);
                            }
                            return id;
                        case 17441:
                            Object objA0211 = c44871L9k.A02(0);
                            C24750yX.A0K(objA0211, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) objA0211;
                            InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(1)).A00;
                            C24750yX.A0C(interfaceC44543KyP);
                            if (str12.length() == 0) {
                                AbstractC47012Maf.A00(c36624HaZ, interfaceC44543KyP, C0RG.A01);
                            } else {
                                C118825ig c118825ig5 = c36624HaZ.A03;
                                if (c118825ig5 != null) {
                                    Context context7 = c118825ig5.A00;
                                    C24750yX.A0C(context7);
                                    C1E6.A0E(new L9u(c36624HaZ, interfaceC44543KyP, 4), ((C137366cA) C272118f.A01(66230)).A08(context7, AbstractC93734aB.A0F(str12), CallerContext.A0C("BKBloksActionSaveImageImpl", AbstractC22351AkC.A00(76)), ((C51p) AbstractC272018e.A05(49243)).A00(context7)), context7.getMainExecutor());
                                }
                            }
                            return id;
                        case 17449:
                            boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(0));
                            C118825ig c118825ig6 = c36624HaZ.A03;
                            if (c118825ig6 != null && (context = c118825ig6.A00) != null && (activityA00 = C48681NHg.A00(context, C48681NHg.A00)) != null && (window = activityA00.getWindow()) != null) {
                                if (zA01) {
                                    window.addFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                                } else {
                                    window.clearFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                                }
                            }
                            return id;
                        case 17450:
                            Object objA0212 = c44871L9k.A02(0);
                            Object objA0213 = c44871L9k.A02(1);
                            C24750yX.A0K(objA0213, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) objA0213;
                            C273418w c273418wA002 = C273518x.A00(65663);
                            C118825ig c118825ig7 = c36624HaZ.A03;
                            if (c118825ig7 != null && (fbUserSession2 = (FbUserSession) c118825ig7.A00(R.id._name_removed__res_0x7f0b026b)) != null) {
                                C28051Cd c28051CdA00 = ((C29071Hm) C1C7.A02(null, fbUserSession2, 131496)).A00(str13);
                                C48c c48cA0A = C273418w.A0A(c273418wA002);
                                c48cA0A.CkH(c28051CdA00, objA0212);
                                c48cA0A.commit();
                            }
                            return id;
                        case 17486:
                            id = A0T();
                            return id;
                        case 17491:
                            Object obj4 = c44871L9k.A00.get(0);
                            C118825ig c118825ig8 = c36624HaZ.A03;
                            id = null;
                            AccessibilityManager accessibilityManager = (AccessibilityManager) ((c118825ig8 == null || (context2 = c118825ig8.A00) == null) ? null : context2.getSystemService("accessibility"));
                            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                                accessibilityEventObtain.setEventType(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                                accessibilityEventObtain.getText().add(obj4);
                                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                            }
                            return id;
                        case 17492:
                            Resources resources = HY0.A00().A00.getResources();
                            if (resources != null && (configuration = resources.getConfiguration()) != null) {
                                id = Float.valueOf(configuration.fontScale);
                            }
                            return id;
                        case 17494:
                            id = Boolean.valueOf(Settings.Secure.getInt(HY0.A00().A00.getContentResolver(), AbstractC36434HSp.A00(321), 0) != 0);
                            return id;
                        case 17495:
                            id = false;
                            if (A2d()) {
                                C118825ig c118825ig9 = c36624HaZ.A03;
                                if (c118825ig9 != null && (context3 = c118825ig9.A00) != null && (contentResolver = context3.getContentResolver()) != null) {
                                    id = Boolean.valueOf(Settings.Global.getFloat(contentResolver, AbstractC93724aA.A00(29), 1.0f) == 0.0f);
                                }
                            } else {
                                id = true;
                            }
                            return id;
                        case 17496:
                            HTZ htz2 = (HTZ) c44871L9k.A00.get(0);
                            if (htz2 != null && (viewA05 = htz2.A05(c36624HaZ.A03)) != null) {
                                viewA05.sendAccessibilityEvent(8);
                            }
                            return id;
                        case 17498:
                            C118825ig c118825ig10 = c36624HaZ.A03;
                            Context context8 = c118825ig10 != null ? c118825ig10.A00 : null;
                            Object objA0214 = c44871L9k.A02(2);
                            C24750yX.A0K(objA0214, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) objA0214;
                            String strA14 = AbstractC44812L6r.A14(c44871L9k, 3);
                            Object objA0215 = c44871L9k.A02(4);
                            C24750yX.A0K(objA0215, "null cannot be cast to non-null type kotlin.collections.List<*>");
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (Object obj5 : (List) objA0215) {
                                if ((obj5 instanceof String) && obj5 != null) {
                                    arrayListA0t2.add(obj5);
                                }
                            }
                            InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 5);
                            InterfaceC44543KyP interfaceC44543KyPA003 = LDQ.A00(c44871L9k, 6);
                            if (context8 != null) {
                                C47251Mey c47251Mey = new C47251Mey();
                                C24750yX.A0J(str14, strA14);
                                Intent intentA0E = C18N.A0E(context8, FBACPSecurityKeySignInActivity.class);
                                intentA0E.putExtra("extra_challenge", str14);
                                intentA0E.putExtra("extra_rpid", strA14);
                                intentA0E.putStringArrayListExtra("extra_allow_credentials", AnonymousClass001.A0v(arrayListA0t2));
                                FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(context8);
                                if (fbFragmentActivityA0K != null) {
                                    fbFragmentActivityA0K.A5G(new LWK(1, interfaceC44543KyPA003, c47251Mey, interfaceC44543KyPA002, c36624HaZ));
                                    AbstractC10200Or.A06(fbFragmentActivityA0K, intentA0E, 42625);
                                }
                            }
                            return id;
                        case 17510:
                            ((C34169GAk) C272118f.A01(98648)).A00 = true;
                            return id;
                        case 17776:
                            z = false;
                            z2 = true;
                            HTZ htz3 = (HTZ) c44871L9k.A00.get(0);
                            boolValueOf = (htz3 == null || (viewA052 = htz3.A05(c36624HaZ.A03)) == null || !viewA052.requestFocus()) ? Boolean.valueOf(z) : Boolean.valueOf(z2);
                            id = boolValueOf;
                            return id;
                        case 17783:
                            z = false;
                            z2 = true;
                            HTZ htz4 = (HTZ) c44871L9k.A00.get(0);
                            if (htz4 != null && (viewA053 = htz4.A05(c36624HaZ.A03)) != null) {
                                InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(viewA053.getContext());
                                viewA053.requestFocus();
                                inputMethodManagerA07.showSoftInput(viewA053, 0);
                                id = boolValueOf;
                                return id;
                            }
                            id = boolValueOf;
                            return id;
                        case 17794:
                            C118825ig c118825ig11 = c36624HaZ.A03;
                            if (c118825ig11 == null) {
                                throw AnonymousClass001.A0P("Called WriteLocalState when not attached to a tree");
                            }
                            List list3 = c44871L9k.A00;
                            String str15 = (String) list3.get(0);
                            Object obj6 = list3.get(1);
                            Object obj7 = list3.get(2);
                            if (obj7 == null) {
                                A2X();
                                throw null;
                            }
                            int iIntValue = ((Number) obj7).intValue();
                            boolValueOf = null;
                            if (str15 != null) {
                                List list4 = c36624HaZ.A0D;
                                if (c36624HaZ.A01 == null) {
                                    throw C18N.A0j();
                                }
                                Integer num = C0RG.A00;
                                A2c(num, str15);
                                if (iIntValue == 0) {
                                    HYL.A04(c118825ig11).A0C(new C36815Hdj(str15, obj6));
                                } else {
                                    if (list4 == null) {
                                        throw AnonymousClass001.A0L("Keypath must be set on environment if trying to WriteLocalState on a depth larger than 0.");
                                    }
                                    if (iIntValue > list4.size()) {
                                        throw AnonymousClass001.A0L("Depth supplied should never exceed the size of the key path.");
                                    }
                                    HYL.A04(c118825ig11).A0C(new C36815Hdj(LDS.A01(num, str15, list4, iIntValue), obj6));
                                    id = boolValueOf;
                                }
                            } else {
                                id = boolValueOf;
                            }
                            return id;
                        default:
                            id = A1u(c36624HaZ, c44871L9k, i2);
                            return id;
                    }
                default:
                    C40248J6l c40248J6l = lbm.A00;
                    if (c40248J6l != null) {
                        String strA00 = HY5.A01.A00(i2);
                        if (strA00 == null) {
                            throw C18N.A0j();
                        }
                        id = c40248J6l.A00(strA00);
                    } else {
                        id = null;
                    }
                    return id;
            }
        } finally {
            if (i == 0 && AbstractC40851qU.A01.Bc3()) {
                AbstractC40851qU.A00();
            }
        }
    }

    public static Object A0V(long j, int i, long j2, FbUserSession fbUserSession, Context context, String str, FragmentActivity fragmentActivity) {
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C0X0 c0x0BH4 = fragmentActivity.BH4();
        C24750yX.A0C(c0x0BH4);
        c03gA0x.element = c0x0BH4;
        C272118f.A01(68362);
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36322443933141892L) && AbstractC22353AkE.A11((C0X0) c03gA0x.element).size() > 0) {
            c03gA0x.element = ((Fragment) AbstractC22353AkE.A11((C0X0) c03gA0x.element).get(0)).getChildFragmentManager();
        }
        ((C2BR) AbstractC272018e.A07(context, 66826)).A00(context, fbUserSession, C18N.A0a(str)).A02(new DM5(c03gA0x, i, j2, j));
        return null;
    }

    public static Object A0W(Account account, AccountManager accountManager, C44984LFy c44984LFy, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str) {
        C36443HSz c36443HSzA0Y;
        String strA03;
        if (((L77) C272118f.A01(65777)).A08("android.permission.GET_ACCOUNTS") || str == null || str.length() == 0 || !C18O.A1V(str, Patterns.EMAIL_ADDRESS) || !AbstractC44810L6p.A1a("gmail.com", str)) {
            c36443HSzA0Y = AbstractC44810L6p.A0Y();
            strA03 = "";
        } else {
            strA03 = c44984LFy.A03(str);
            if (strA03 == null) {
                Integer num = C0RG.A00;
                C24750yX.A0F(accountManager);
                C18P.A1I(num, accountManager);
                ListenableFuture listenableFutureSubmit = ECH.A0p(c44984LFy.A02).submit(new OHE(5, account, accountManager, c44984LFy, num));
                C24750yX.A0C(listenableFutureSubmit);
                C1E6.A0E(new O55(c36624HaZ, c44984LFy, interfaceC44543KyP, str, 1), listenableFutureSubmit, AbstractC93734aB.A1F(16421));
                return null;
            }
            c36443HSzA0Y = AbstractC44810L6p.A0Y();
        }
        AbstractC44812L6r.A1S(c36624HaZ, c36443HSzA0Y, interfaceC44543KyP, strA03, 0);
        return null;
    }

    public static Object A0X(Context context) {
        if (!C18P.A0Y().A2I) {
            AbstractC272018e.A05(132401);
            NCI.A00(context, new GUS(context, 24)).show();
            return null;
        }
        if (!((InterfaceC36412HRm) C272118f.A01(98432)).BRl()) {
            AbstractC22359AkK.A16(context, A03(context));
            return null;
        }
        AbstractC272018e.A05(99515);
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
        c23061AwOA0b.A04();
        c23061AwOA0b.A0M(2132029787);
        c23061AwOA0b.A05(2132029786);
        c23061AwOA0b.A0D(DialogInterfaceOnClickListenerC48745NQr.A00, 2132021598);
        c23061AwOA0b.A03();
        return null;
    }

    public static Object A0Y(Context context) {
        if (!((InterfaceC36412HRm) C272118f.A01(98432)).BRl()) {
            AbstractC22359AkK.A16(context, A03(context));
            return null;
        }
        AbstractC272018e.A05(99515);
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
        c23061AwOA0b.A04();
        c23061AwOA0b.A0M(2132029787);
        c23061AwOA0b.A05(2132029786);
        c23061AwOA0b.A0D(DialogInterfaceOnClickListenerC48745NQr.A00, 2132021598);
        c23061AwOA0b.A03();
        return null;
    }

    public static Object A0Z(Context context, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        List<MessengerAccountInfo> listAX6 = ((InterfaceC36412HRm) C272118f.A01(98432)).AX6();
        ArrayList<Map> arrayListA0t = AnonymousClass001.A0t();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context, 65552);
        C34414GQf c34414GQf = (C34414GQf) AbstractC272018e.A05(100693);
        HashMap mapA04 = c34414GQf.A04(listAX6);
        for (MessengerAccountInfo messengerAccountInfo : listAX6) {
            String str = messengerAccountInfo.A0A;
            if (str != null) {
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                String strA03 = c34414GQf.A03(context, fbUserSessionA06, messengerAccountInfo, mapA04);
                String str2 = messengerAccountInfo.A0D ? "PROFILE" : "LOGGED_OUT";
                if (str.equals(((FbUserSessionImpl) fbUserSessionA06).A00)) {
                    str2 = "CURRENT";
                }
                String str3 = messengerAccountInfo.A05;
                String str4 = messengerAccountInfo.A06;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("company_switcher_row_userid", str);
                mapA0w.put("company_switcher_row_user_type", str2);
                if (str3 != null) {
                    mapA0w.put("company_switcher_row_username", str3);
                }
                if (str4 != null) {
                    mapA0w.put("company_switcher_row_profile_pic", str4);
                }
                if (strA03 != null) {
                    mapA0w.put("company_switcher_row_subtitle", strA03);
                }
                arrayListA0t.add(mapA0w);
            }
        }
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        for (Map map : arrayListA0t) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    AbstractC44813L6s.A1C(itA12, jSONObjectA15);
                }
                jSONArrayA12.put(jSONObjectA15);
            } catch (JSONException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyP, jSONArrayA12.toString());
        return null;
    }

    public static Object A0a(View view, C118825ig c118825ig, HTZ htz, AbstractMap abstractMap) {
        View viewA05 = htz.A05(c118825ig);
        C24750yX.A0K(viewA05, "null cannot be cast to non-null type android.view.ViewGroup");
        int iIndexOfChild = ((ViewGroup) viewA05).indexOfChild(view);
        if (iIndexOfChild < 0) {
            abstractMap.put("error", "child_not_found");
            return abstractMap;
        }
        abstractMap.put("position", Integer.valueOf(iIndexOfChild));
        abstractMap.put("x_start", Integer.valueOf(view.getLeft()));
        abstractMap.put("y_start", Integer.valueOf(view.getTop()));
        abstractMap.put("rotation", Float.valueOf(view.getRotation()));
        abstractMap.put("scale", Float.valueOf(view.getScaleX()));
        abstractMap.put("x_translation", Float.valueOf(view.getTranslationX()));
        abstractMap.put("y_translation", Float.valueOf(view.getTranslationY()));
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        RectF rectF = new RectF(rect);
        view.getMatrix().mapRect(rectF);
        abstractMap.put("left", Float.valueOf(rectF.left));
        abstractMap.put("top", Float.valueOf(rectF.top));
        abstractMap.put("bottom", Float.valueOf(rectF.bottom));
        abstractMap.put("right", Float.valueOf(rectF.right));
        return abstractMap;
    }

    public static Object A0b(HT8 ht8, C36624HaZ c36624HaZ, C44871L9k c44871L9k, List list) {
        if (!list.isEmpty()) {
            ht8.A0K(false);
            C118825ig c118825igA0A = A0A(c36624HaZ, c44871L9k, 1);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HTZ htz = (HTZ) it.next();
                if (htz != null) {
                    HTZ htzA0D = A0D(c118825igA0A, c36624HaZ, htz);
                    C24750yX.A0C(htzA0D);
                    String strA11 = AbstractC22357AkI.A11(htzA0D, "default", 34);
                    int iHashCode = strA11.hashCode();
                    if (iHashCode != -1829997182) {
                        if (iHashCode != -1367724422) {
                            if (iHashCode != 1544803905 || !strA11.equals("default")) {
                                throw AbstractC10760Rg.A04("Unsupported alert action style: ", strA11);
                            }
                            ht8.A0G(new NQZ(c36624HaZ, htzA0D, 0), A2M(htzA0D, ""));
                        } else {
                            if (!strA11.equals("cancel")) {
                                throw AbstractC10760Rg.A04("Unsupported alert action style: ", strA11);
                            }
                            ht8.A0F(new NQZ(c36624HaZ, htzA0D, 0), A2M(htzA0D, ""));
                        }
                    } else {
                        if (!strA11.equals("destructive")) {
                            throw AbstractC10760Rg.A04("Unsupported alert action style: ", strA11);
                        }
                        ht8.A0E(new NQZ(c36624HaZ, htzA0D, 0), A2M(htzA0D, ""));
                    }
                }
            }
        }
        AbstractC22355AkG.A17(ht8);
        return null;
    }

    public static Object A0c(FbUserSession fbUserSession, CallerContext callerContext, C271918d c271918d, C273418w c273418w, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, Object obj, Object obj2, String str, String str2) {
        String str3;
        String str4 = str2;
        if (str4.length() == 0 || AbstractC18130li.A0Q(str4)) {
            str4 = ((FbUserSessionImpl) fbUserSession).A00;
        }
        Object objA0D = C273418w.A0D(c273418w);
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A0N), new C22561Ang(C273318u.A00(67863), fbUserSession, obj2, objA0D, (InterfaceC09350Kg) null, 30), AbstractC93754aD.A10(), 2);
        DblLiteCredentials dblLiteCredentialsA01 = ((C37981kX) C272118f.A01(16683)).A01(str4);
        if (dblLiteCredentialsA01 == null || (str3 = dblLiteCredentialsA01.nonce) == null || str3.length() == 0) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("login_source", str);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("account_id", str4);
            bundleA0G.putString("flow", "caa_login_dbl_opt_in");
            C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, callerContext, (BlueServiceOperationFactory) c271918d.get(), "get_dbl_nonce", -1786549918);
            c1erA00.A0A = false;
            C1EZ c1ezA00 = C1ER.A00(c1erA00, true);
            C24750yX.A0C(c1ezA00);
            C1E6.A0D(new O55(c273418w, mapA0w, obj, str, 3), c1ezA00);
            if (interfaceC44543KyP != null) {
                AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0d(C44894LAn c44894LAn, C36624HaZ c36624HaZ, HTZ htz, Object obj, int i, int i2) {
        long jA07;
        if (htz.getBoolean(35, false)) {
            synchronized (obj) {
                Set set = c44894LAn.A01;
                Integer numValueOf = Integer.valueOf(i2);
                if (set.contains(numValueOf)) {
                    C18N.A0V(c44894LAn.A00).markerDrop(i2, i);
                } else {
                    set.add(numValueOf);
                }
            }
        }
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        if (interfaceC44543KyPA0A != null) {
            Object objA00 = AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyPA0A);
            if (objA00 instanceof Number) {
                jA07 = AnonymousClass001.A07(objA00);
                if (jA07 <= 0) {
                    jA07 = -1;
                }
            }
        }
        String string = htz.getString(45);
        if (string != null) {
            C18N.A0V(c44894LAn.A00).markerLinkPivot(i2, i, string);
        }
        String strA0H = htz.A0H();
        if (strA0H == null) {
            C18N.A0W(c44894LAn.A00).markerStart(i2, i, jA07, TimeUnit.MILLISECONDS);
            return null;
        }
        AbstractC85643yp.A00(C18N.A0W(c44894LAn.A00), new C85633yo(strA0H, true), TimeUnit.MILLISECONDS, i2, i, jA07, true);
        return null;
    }

    public static Object A0e(LD7 ld7, HashMap map, String str) {
        if (ld7 != null) {
            Context context = ((AbstractC36523HXa) ld7).A00;
            C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
            Bundle bundleA0G = C18N.A0G();
            N4M.A01(bundleA0G, c49946O5fA0M);
            LGO lgo = new LGO(null, null, null, null, null, str, null, null, map, AnonymousClass001.A0t(), null, null, null, -1, 0, -1L, -1L, false, false);
            AbstractC48679NHa.A00(context, str, null, map);
            LGO.A04(bundleA0G, lgo);
            LDW ldwA00 = AbstractC47010Mad.A00(bundleA0G, 100, false);
            InterfaceC875145m interfaceC875145mA02 = ld7.A02();
            if (interfaceC875145mA02 != null) {
                interfaceC875145mA02.DA6(ldwA00, C0RG.A0Y, str);
                return null;
            }
        }
        C24750yX.A0G(str, 1);
        ((C44827L7j) AbstractC272018e.A05(131714)).A0B(((AbstractC36523HXa) ld7).A00, new C46106LqV(null, null, str, null, map, C18N.A10(), 719983200, false));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2 A[Catch: IllegalStateException -> 0x0136, TryCatch #0 {IllegalStateException -> 0x0136, blocks: (B:69:0x00b6, B:71:0x00c2, B:74:0x00fd, B:75:0x0101, B:78:0x0108, B:81:0x012f, B:82:0x0135), top: B:85:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012f A[Catch: IllegalStateException -> 0x0136, TRY_ENTER, TryCatch #0 {IllegalStateException -> 0x0136, blocks: (B:69:0x00b6, B:71:0x00c2, B:74:0x00fd, B:75:0x0101, B:78:0x0108, B:81:0x012f, B:82:0x0135), top: B:85:0x00b6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0f(AbstractC36523HXa abstractC36523HXa, C0M4 c0m4, C36624HaZ c36624HaZ, HTZ htz, C44871L9k c44871L9k, int i) {
        HTZ htzA01;
        C49955O5s c49955O5s;
        C44944LDo c44944LDoA00;
        String str;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        String str2;
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type com.instagram.common.bloks.BloksParseResult");
        HYD hyd = (HYD) objA01;
        int i2 = htz.getInt(40, -1);
        if (-1 == i2) {
            str2 = "invalid_param_ttiMarkerId";
        } else {
            Map map = (Map) AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, htz.A0B());
            if (map == null) {
                str2 = "null_param_analyticsExtras";
            } else {
                String strA0H = htz.A0H();
                if (strA0H == null) {
                    str2 = "null_param_screenId";
                } else {
                    Object objA012 = HTZ.A01(htz, 36);
                    try {
                        if (objA012 instanceof List) {
                            htzA01 = LFN.A01((List) objA012, 15932);
                            if (htzA01 != null && (interfaceC44543KyPAnO = htzA01.AnO(40)) != null) {
                                c49955O5s = new C49955O5s(c36624HaZ, interfaceC44543KyPAnO, 3);
                            }
                            htzA01.getBoolean(48, false);
                            ((C44894LAn) c0m4.get()).A00(537729057, i, "parse_parameters_end");
                            C48198Mvn c48198Mvn = new C48198Mvn();
                            c48198Mvn.A00 = i2;
                            c48198Mvn.A04 = hyd;
                            C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
                            LGO lgo = new LGO(null, null, null, null, null, null, null, null, null, AnonymousClass001.A0t(), map, null, null, -1, i2, -1L, -1L, false, false);
                            ((C44894LAn) c0m4.get()).A00(537729057, i, "cds_push_invocation_start");
                            Context context = abstractC36523HXa.A00;
                            Integer num = C0RG.A0C;
                            c44944LDoA00 = NO5.A00(context);
                            if (c44944LDoA00 != null) {
                                throw AnonymousClass001.A0P("Cannot push a new Screen without an existing bottom sheet.");
                            }
                            InterfaceC50568OZd interfaceC50568OZdA01 = NP3.A01(context, lgo, NP3.A00(c44944LDoA00), hyd, c49946O5f, strA0H);
                            C44935LDd c44935LDd = new C44935LDd(null);
                            C24750yX.A0G(C44945LDp.A05, 0);
                            C44945LDp c44945LDpA01 = C44943LDn.A01(c49955O5s, num);
                            C49954O5r c49954O5r = c44944LDoA00.A04;
                            LDX ldx = c49954O5r.A00;
                            Context context2 = (Context) c49954O5r.A02.invoke();
                            C24750yX.A0G(context2, 0);
                            C44937LDf c44937LDf = (C44937LDf) ldx.A0O.peek();
                            if (c44937LDf == null) {
                                str = "Cannot push to an empty bottom sheet. Please call open() to show new Screen content in the bottom sheet.";
                            } else {
                                if (!ldx.A0K) {
                                    InterfaceC50568OZd interfaceC50568OZd = c44937LDf.A03;
                                    interfaceC50568OZd.stop();
                                    interfaceC50568OZd.C3x(false);
                                    LDX.A00(context2, ldx, c44945LDpA01, interfaceC50568OZdA01, c44935LDd);
                                    ((C44894LAn) c0m4.get()).A00(537729057, i, "cds_push_invocation_end");
                                    C18N.A0V(((C44894LAn) c0m4.get()).A00).markerEnd(537729057, i, (short) 2);
                                    return null;
                                }
                                str = "Attempting to push to a dismissing sheet. The content will not be displayed properly";
                            }
                            AbstractC36971HgL.A02("CDSBloksBottomSheetDelegate", str);
                            ((C44894LAn) c0m4.get()).A00(537729057, i, "cds_push_invocation_end");
                            C18N.A0V(((C44894LAn) c0m4.get()).A00).markerEnd(537729057, i, (short) 2);
                            return null;
                        }
                        htzA01 = null;
                        Context context3 = abstractC36523HXa.A00;
                        Integer num2 = C0RG.A0C;
                        c44944LDoA00 = NO5.A00(context3);
                        if (c44944LDoA00 != null) {
                        }
                    } catch (IllegalStateException unused) {
                        NKO.A00("cds_push_exception_IllegalStateException", i);
                        return null;
                    }
                    c49955O5s = null;
                    if (htzA01 != null) {
                        htzA01.getBoolean(48, false);
                    }
                    ((C44894LAn) c0m4.get()).A00(537729057, i, "parse_parameters_end");
                    C48198Mvn c48198Mvn2 = new C48198Mvn();
                    c48198Mvn2.A00 = i2;
                    c48198Mvn2.A04 = hyd;
                    C49946O5f c49946O5f2 = new C49946O5f(c48198Mvn2);
                    LGO lgo2 = new LGO(null, null, null, null, null, null, null, null, null, AnonymousClass001.A0t(), map, null, null, -1, i2, -1L, -1L, false, false);
                    ((C44894LAn) c0m4.get()).A00(537729057, i, "cds_push_invocation_start");
                }
            }
        }
        NKO.A00(str2, i);
        return null;
    }

    public static Object A0g(AbstractC36523HXa abstractC36523HXa, C273418w c273418w, C273418w c273418w2, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Object objA00 = c44871L9k.A00();
        C24750yX.A0C(objA00);
        Object objA01 = c44871L9k.A01();
        C24750yX.A0C(objA01);
        List list = c44871L9k.A00;
        InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 2);
        InterfaceC44543KyP interfaceC44543KyPA0K2 = A0K(list, 3);
        objA01.equals("front");
        C186188pa c186188pa = (C186188pa) C273418w.A0D(c273418w);
        Fragment fragment = ((LD7) abstractC36523HXa).A01;
        C51q c51qA0C = c186188pa.A0C(fragment.requireActivity());
        Context context = abstractC36523HXa.A00;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        C24750yX.A0K(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.facebook.base.activity.FbFragmentActivity");
        N7J.A00(context, (FbFragmentActivity) fragmentActivityRequireActivity, new C49030NfL(c273418w2, (C118825ig) objA00, c36624HaZ, interfaceC44543KyPA0K, interfaceC44543KyPA0K2), c51qA0C);
        return null;
    }

    public static Object A0h(AbstractC36523HXa abstractC36523HXa, C273418w c273418w, GQ8 gq8, C36624HaZ c36624HaZ, HTZ htz, String str) {
        String strA0I = htz.A0I();
        if (strA0I == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        List listAwH = htz.AwH(42);
        if (listAwH == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC44543KyP interfaceC44543KyPA0C = htz.A0C();
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(49);
        FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
        C48199Mvo c48199Mvo = new C48199Mvo(fbUserSessionA00, abstractC36523HXa, c273418w, gq8, c36624HaZ, interfaceC44543KyPAnO, interfaceC44543KyPA0C, interfaceC44543KyPA0A, interfaceC44543KyPA0B, str, strA0I, listAwH);
        C24750yX.A0G(fbUserSessionA00, 0);
        C46265LvH c46265LvH = new C46265LvH((C4GJ) C1C7.A02(null, fbUserSessionA00, 16585));
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46265LvH, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new L7O(c46265LvH, mailboxFutureImplA04, str, 9), false);
        L8H.A00(mailboxFutureImplA04, c48199Mvo, 8);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0i(AbstractC36523HXa abstractC36523HXa, C36624HaZ c36624HaZ, HTZ htz, long j) {
        ThreadKey threadKeyA05;
        C49590Nr5 c49590Nr5;
        String strA0I = htz.A0I();
        if (strA0I == null) {
            throw AnonymousClass001.A0O();
        }
        boolean z = htz.getBoolean(35, true);
        InterfaceC44543KyP interfaceC44543KyPA0C = htz.A0C();
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        int iHashCode = strA0I.hashCode();
        if (iHashCode == -1310033394) {
            if (strA0I.equals(C18M.A00(129))) {
                threadKeyA05 = ThreadKey.A05(j);
                c49590Nr5 = new C49590Nr5(c36624HaZ, interfaceC44543KyPA0C, interfaceC44543KyPA0A, z);
                if (threadKeyA05.A1L()) {
                }
                ((C32844FdC) C273318u.A05(abstractC36523HXa.A00, 100137)).A00(c49590Nr5, j);
                return null;
            }
            AbstractC36680HbT.A00(c36624HaZ, AbstractC44812L6r.A0v(), interfaceC44543KyPA0A);
            return null;
        }
        if (iHashCode == -847554162) {
            if (strA0I.equals("P2P_GROUP")) {
                threadKeyA05 = ThreadKey.A0A(j);
                c49590Nr5 = new C49590Nr5(c36624HaZ, interfaceC44543KyPA0C, interfaceC44543KyPA0A, z);
                if (threadKeyA05.A1L()) {
                }
                ((C32844FdC) C273318u.A05(abstractC36523HXa.A00, 100137)).A00(c49590Nr5, j);
                return null;
            }
            AbstractC36680HbT.A00(c36624HaZ, AbstractC44812L6r.A0v(), interfaceC44543KyPA0A);
            return null;
        }
        if (iHashCode == -80806092 && strA0I.equals("COMMUNITY_SUBTHREAD")) {
            threadKeyA05 = ThreadKey.A06(j);
            c49590Nr5 = new C49590Nr5(c36624HaZ, interfaceC44543KyPA0C, interfaceC44543KyPA0A, z);
            if (!threadKeyA05.A1L() || threadKeyA05.A1I()) {
                ((C32844FdC) C273318u.A05(abstractC36523HXa.A00, 100137)).A00(c49590Nr5, j);
                return null;
            }
            Object objA05 = AbstractC272018e.A05(148067);
            FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
            C18O.A1L(abstractC36523HXa, 0, fbUserSessionA00);
            if (abstractC36523HXa instanceof LD7) {
                C07L c07l = ((LD7) abstractC36523HXa).A02.A0U;
                if (c07l.A0B().size() >= 1) {
                    List listA0B = c07l.A0B();
                    C24750yX.A0C(listA0B);
                    LifecycleOwner viewLifecycleOwner = ((Fragment) AbstractC12100Xa.A0W(listA0B)).getViewLifecycleOwner();
                    Context context = abstractC36523HXa.A00;
                    AbstractC272018e.A05(83074);
                    LiveData liveData = D0C.A00(context, fbUserSessionA00, threadKeyA05).A04;
                    liveData.observe(viewLifecycleOwner, new DGL(new C22435AlZ(4, objA05, context, liveData, viewLifecycleOwner, fbUserSessionA00, threadKeyA05, c49590Nr5), 115));
                }
            }
            return null;
        }
        AbstractC36680HbT.A00(c36624HaZ, AbstractC44812L6r.A0v(), interfaceC44543KyPA0A);
        return null;
    }

    public static Object A0j(AbstractC36523HXa abstractC36523HXa, C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws NumberFormatException {
        C0X0 c0x0 = ((LD7) abstractC36523HXa).A02;
        Context context = abstractC36523HXa.A00;
        FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
        List list = c44871L9k.A00;
        long j = Long.parseLong(String.valueOf(list.get(0)));
        C2M9 c2m9A00 = ((C2M8) C272118f.A01(68565)).A00(Integer.parseInt(String.valueOf(list.get(1))));
        String strValueOf = String.valueOf(list.get(2));
        EnumC32452FKu enumC32452FKu = C24750yX.areEqual(strValueOf, "thread") ? EnumC32452FKu.A03 : C24750yX.areEqual(strValueOf, "thread_and_calls") ? EnumC32452FKu.A04 : EnumC32452FKu.A05;
        ThreadKey threadKeyA0N = ThreadKey.A0N(j, Long.parseLong(((FbUserSessionImpl) fbUserSessionA00).A02));
        if (C2M9.A09 == c2m9A00) {
            threadKeyA0N = ThreadKey.A05(j);
        } else if (C2M9.A0D == c2m9A00) {
            threadKeyA0N = ThreadKey.A0A(j);
        } else if (C2M9.A0H == c2m9A00) {
            threadKeyA0N = ThreadKey.A0D(j);
        }
        C273418w c273418wA01 = C273318u.A01(context, 100133);
        InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(3)).A00;
        if (interfaceC44543KyP != null) {
            if (!((C40321pS) C273318u.A05(context, 16689)).A0A(fbUserSessionA00, threadKeyA0N.A06)) {
                ((C34203GCg) C273418w.A0D(c273418wA01)).A02(c0x0, threadKeyA0N, enumC32452FKu, new Go9(interfaceC44543KyP, c36624HaZ, 1), "MSGBloksIXTMuteThreadImplementation");
                return null;
            }
            Integer num = C0RG.A0j;
            if (((C4HN) C273318u.A05(context, 66318)).Bkv(fbUserSessionA00, null, threadKeyA0N, FL9.A04, enumC32452FKu, num)) {
                AbstractC36680HbT.A00(c36624HaZ, new C44871L9k(C24750yX.A07(AbstractC33415FpG.A00(num))), interfaceC44543KyP);
                return null;
            }
        }
        return null;
    }

    public static Object A0k(AbstractC36523HXa abstractC36523HXa, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        MHC mhcValueOf;
        FragmentActivity fragmentActivityA05 = A05(abstractC36523HXa);
        LxI lxI = LxI.A00;
        Context context = abstractC36523HXa.A00;
        Object objA02 = c44871L9k.A02(1);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        List list = (List) objA02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(C24750yX.areEqual(it.next(), "subs") ? EnumC46557MFk.A03 : EnumC46557MFk.A02);
        }
        Object objA022 = c44871L9k.A02(2);
        C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA022;
        Object objA023 = c44871L9k.A02(3);
        C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        List list2 = (List) objA023;
        String strA14 = AbstractC44812L6r.A14(c44871L9k, 4);
        String strA142 = AbstractC44812L6r.A14(c44871L9k, 5);
        Object objA024 = c44871L9k.A02(6);
        C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        Map map = (Map) objA024;
        String strA0c = AnonymousClass001.A0c("app_name", map);
        if (strA0c == null) {
            strA0c = "";
        }
        String strA0c2 = AnonymousClass001.A0c("catalog_type", map);
        if (strA0c2 == null || (mhcValueOf = MHC.valueOf(strA0c2)) == null) {
            mhcValueOf = MHC.A02;
        }
        String strA0t = AbstractC93744aC.A0t("session_id", map);
        Object obj = map.get("disable_client_iap_enabled_check");
        if (obj == null) {
            obj = "";
        }
        boolean zEquals = obj.equals("true");
        Object obj2 = map.get("pre_fetch_product");
        if (obj2 == null) {
            obj2 = "";
        }
        boolean zEquals2 = obj2.equals("true");
        String strA143 = AbstractC44812L6r.A14(c44871L9k, 7);
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 8);
        LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("status", "NOT_FETCHED"), C18N.A17("fetch_status_error_code", ""), C18N.A17("fetch_status_error_description", ""), C18N.A17("product_status", ""), C18N.A17("product_price", C18N.A10()), C18N.A17("purchase_product_status", ""), C18N.A17("purchase_product_status_error_code", ""), C18N.A17("purchase_product_status_error_description", ""), C18N.A17(AbstractC93724aA.A00(366), ""), C18N.A17("external_transaction_id", ""), C18N.A17("price_info", C18N.A10()));
        InterfaceC164807mn c104544v4 = C24750yX.areEqual(strA143, "BUY") ? new C104544v4() : new C49711Nuv();
        c104544v4.DC9();
        c104544v4.BiQ("fetch_price_and_buy_action_start");
        AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new FbInAppPurchaseFetchPriceAndBuy$evaluateImp$1(context, fragmentActivityA05, lxI, c104544v4, mhcValueOf, c36624HaZ, interfaceC44543KyPA00, str, strA143, strA0c, strA0t, strA14, strA142, arrayListA1R, list2, linkedHashMapA07, map, null, zEquals, zEquals2), AbstractC22356AkH.A13(fragmentActivityA05), 2);
        lxI.A00 = null;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A0l(AbstractC36523HXa abstractC36523HXa, C36624HaZ c36624HaZ, C44871L9k c44871L9k, C03G c03g) {
        Context context = abstractC36523HXa.A00;
        if (context instanceof InterfaceC36265HLr) {
            LD7 ld7 = (LD7) abstractC36523HXa;
            C0X0 c0x0 = ld7.A02;
            c03g.element = ld7.A01;
            HRJ hrj = (HRJ) C273318u.A05(context, 65696);
            HTZ htz = (HTZ) A2K(c44871L9k.A00, 0);
            String strA11 = AbstractC22357AkI.A11(htz, "", 40);
            String strA112 = AbstractC22357AkI.A11(htz, "", 41);
            String strA113 = AbstractC22357AkI.A11(htz, "", 38);
            String strA2M = A2M(htz, "");
            String strA114 = AbstractC22357AkI.A11(htz, ConstantsKt.CAMERA_ID_FRONT, 43);
            String strA115 = AbstractC22357AkI.A11(htz, "", 44);
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(42);
            if (AbstractC18130li.A0Q(strA114)) {
                C48191Mvf c48191Mvf = new C48191Mvf(context, hrj, c36624HaZ, interfaceC44543KyPAnO, strA112, strA113, strA2M, strA11, c03g);
                AbstractC272018e.A05(100149);
                FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
                C24750yX.A0G(fbUserSessionA00, 0);
                C46265LvH c46265LvH = new C46265LvH((C4GJ) C1C7.A05(fbUserSessionA00, 16585));
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46265LvH, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new L7O(c46265LvH, mailboxFutureImplA04, strA115, 7), false);
                L8H.A00(mailboxFutureImplA04, c48191Mvf, 9);
                return null;
            }
            hrj.D9q(c0x0, (InterfaceC36265HLr) context, new C49588Nr3(c36624HaZ, interfaceC44543KyPAnO), ThreadKey.A0N(Long.parseLong(strA114), Long.parseLong(((FbUserSessionImpl) AbstractC44953LDy.A00(c36624HaZ)).A02)), strA113, strA2M, strA11);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0088, code lost:
    
        if (r1.equals("long") != false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0m(AbstractC36523HXa abstractC36523HXa, C44871L9k c44871L9k, Object obj) {
        Fragment fragment;
        View view;
        View rootView;
        LD7 ld7 = (LD7) abstractC36523HXa;
        if (ld7 == null || (((view = (fragment = ld7.A01).mView) == null || (rootView = view.getRootView()) == null) && (rootView = fragment.mView) == null)) {
            return null;
        }
        HTZ htz = (HTZ) A2K(c44871L9k.A00, 0);
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT = null;
        String strA0G = null;
        int i = 0;
        String str = "";
        if (htz != null) {
            String string = htz.getString(40);
            if (string == null) {
                string = "";
            }
            str = string;
            strA0G = htz.A0G();
            String strA0H = htz.A0H();
            if (strA0H != null) {
                int iHashCode = strA0H.hashCode();
                if (iHashCode != 3327612) {
                    if (iHashCode == 109413500) {
                        if (strA0H.equals("short")) {
                            i = -1;
                        }
                        throw AbstractC10760Rg.A04("can't parse unknown duration: ", strA0H);
                    }
                    if (iHashCode == 240880789 && strA0H.equals("indefinite")) {
                        i = -2;
                    }
                    throw AbstractC10760Rg.A04("can't parse unknown duration: ", strA0H);
                }
            }
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(41);
            if (interfaceC44543KyPAnO != null) {
                viewOnClickListenerC48816NbT = new ViewOnClickListenerC48816NbT(obj, interfaceC44543KyPAnO, 2);
            }
        }
        ((C93834aM) C273318u.A05(abstractC36523HXa.A00, 67082)).A01(viewOnClickListenerC48816NbT, rootView, abstractC36523HXa.A02.A01, null, str, strA0G, i);
        return null;
    }

    public static Object A0n(AbstractC36523HXa abstractC36523HXa, C44871L9k c44871L9k, Object obj) throws NumberFormatException {
        ThreadKey threadKeyA0N;
        Context context = abstractC36523HXa.A00;
        ViewerContext viewerContext = (ViewerContext) C273318u.A05(context, 66264);
        long j = Long.parseLong(c44871L9k.A00().toString());
        long j2 = Long.parseLong(c44871L9k.A01().toString());
        long j3 = EnumC77263iL.A0C.mValue;
        if (Long.valueOf(j3) == null || j2 != j3) {
            long j4 = EnumC77263iL.A0G.mValue;
            if (Long.valueOf(j4) != null && j2 == j4) {
                threadKeyA0N = ThreadKey.A0N(j, AbstractC93734aB.A09(viewerContext.mUserId));
            }
            return null;
        }
        threadKeyA0N = ThreadKey.A0A(j);
        ((C5Rw) C273318u.A05(context, 99300)).A02(threadKeyA0N).A03(new Gk8(1, context, abstractC36523HXa, threadKeyA0N, obj));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x009a A[PHI: r0
      0x009a: PHI (r0v17 X.O5s) = (r0v8 X.O5s), (r0v18 X.O5s) binds: [B:110:0x00f1, B:100:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0o(C0M4 c0m4, C0M4 c0m42, C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k, Object obj, int i) {
        HTZ htzA01;
        C49955O5s c49955O5s;
        InterfaceC875145m interfaceC875145mA02;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        String str;
        Context context = c118825ig.A00;
        if (context == null) {
            str = "null_param_androidContext";
        } else {
            List list = c44871L9k.A00;
            HTZ htz = (HTZ) list.get(0);
            if (htz == null) {
                str = "null_param_syncScreenOptions";
            } else {
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type com.instagram.common.bloks.BloksParseResult");
                HYD hyd = (HYD) objA01;
                HTZ htz2 = (HTZ) list.get(2);
                if (htz2 == null) {
                    str = "null_param_openScreenOptions";
                } else {
                    int i2 = htz.getInt(40, -1);
                    if (-1 == i2) {
                        str = "invalid_param_ttiMarkerId";
                    } else {
                        String strA0H = htz.A0H();
                        if (strA0H == null) {
                            str = "null_param_screenId";
                        } else {
                            Map map = (Map) AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, htz.A0B());
                            if (map == null) {
                                str = "null_param_analyticsExtras";
                            } else {
                                String string = htz.getString(43);
                                if (string == null) {
                                    str = "null_param_appId";
                                } else {
                                    Object objA012 = HTZ.A01(htz, 36);
                                    if (objA012 instanceof List) {
                                        htzA01 = LFN.A01((List) objA012, 15932);
                                        if (htzA01 != null && (interfaceC44543KyPAnO = htzA01.AnO(40)) != null) {
                                            c49955O5s = new C49955O5s(c36624HaZ, interfaceC44543KyPAnO, 2);
                                        }
                                        boolean z = htzA01.getBoolean(48, false);
                                        ((C44894LAn) c0m42.get()).A00(537738084, i, "parse_parameters_end");
                                        String str2 = null;
                                        boolean z2 = false;
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        if (!((C4MQ) C273418w.A0D(ECG.A0M())).Ac4(2324148627980894091L)) {
                                            str2 = string;
                                            z2 = true;
                                        }
                                        LGO lgo = new LGO(null, null, null, null, null, str2, null, null, null, arrayListA0t, map, null, null, -1, i2, -1L, -1L, z2, false);
                                        synchronized (NJ7.class) {
                                            if (NJ7.A00 == null) {
                                                NJ7.A00 = new NJ7();
                                            }
                                        }
                                        C48198Mvn c48198Mvn = new C48198Mvn();
                                        c48198Mvn.A00 = i2;
                                        c48198Mvn.A04 = hyd;
                                        c48198Mvn.A0A = strA0H;
                                        c48198Mvn.A07 = AbstractC44978LFp.A04(c36624HaZ, htz2);
                                        if ((obj instanceof LD7) && (interfaceC875145mA02 = ((LD7) obj).A02()) != null) {
                                            c48198Mvn.A02 = interfaceC875145mA02;
                                        }
                                        ((C44894LAn) c0m4.get()).A00(537738084, i, "cds_push_invocation_start");
                                        try {
                                            NJ7.A01(context, lgo, new C49946O5f(c48198Mvn), null, c49955O5s, null, string, 0, z);
                                            ((C44894LAn) c0m4.get()).A00(537738084, i, "cds_push_invocation_end");
                                            C18N.A0V(((C44894LAn) c0m4.get()).A00).markerEnd(537738084, i, (short) 2);
                                            return null;
                                        } catch (IllegalStateException unused) {
                                            NKS.A00("cds_push_exception_IllegalStateException", i);
                                            return null;
                                        }
                                    }
                                    htzA01 = null;
                                    c49955O5s = null;
                                    if (htzA01 != null) {
                                        if (htzA01.getBoolean(48, false)) {
                                        }
                                    }
                                    ((C44894LAn) c0m42.get()).A00(537738084, i, "parse_parameters_end");
                                    String str22 = null;
                                    boolean z22 = false;
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    if (!((C4MQ) C273418w.A0D(ECG.A0M())).Ac4(2324148627980894091L)) {
                                    }
                                    LGO lgo2 = new LGO(null, null, null, null, null, str22, null, null, null, arrayListA0t2, map, null, null, -1, i2, -1L, -1L, z22, false);
                                    synchronized (NJ7.class) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        NKS.A00(str, i);
        return null;
    }

    public static Object A0p(TreeJNI treeJNI, C44871L9k c44871L9k, List list) {
        int size = list.size() - 2;
        if (1 <= size) {
            int i = 1;
            while (true) {
                treeJNI = (TreeJNI) treeJNI.getField_UNTYPED(A2O(c44871L9k, i));
                if (treeJNI == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    int i2 = 1;
                    if (1 <= i) {
                        while (true) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append('.');
                            sbA0k2.append(AbstractC44810L6p.A0e(c44871L9k, i2));
                            AnonymousClass001.A1H(sbA0k, sbA0k2);
                            if (i2 == i) {
                                break;
                            }
                            i2++;
                        }
                    }
                    throw AbstractC10760Rg.A06("BKPandoRequire: Got unexpected null at field ", sbA0k.toString());
                }
                if (i == size) {
                    break;
                }
                i++;
            }
        }
        Object field_UNTYPED = treeJNI.getField_UNTYPED(A2O(c44871L9k, list.size() - 1));
        if (field_UNTYPED != null) {
            return field_UNTYPED;
        }
        int size2 = list.size() - 1;
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        int i3 = 1;
        if (1 <= size2) {
            while (true) {
                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                sbA0k4.append('.');
                sbA0k4.append(AbstractC44810L6p.A0e(c44871L9k, i3));
                AnonymousClass001.A1H(sbA0k3, sbA0k4);
                if (i3 == size2) {
                    break;
                }
                i3++;
            }
        }
        throw AbstractC10760Rg.A06("BKPandoRequire: Got unexpected null at field ", sbA0k3.toString());
    }

    public static Object A0q(C40214J5c c40214J5c, C44871L9k c44871L9k) {
        Object objA0u;
        try {
            C273418w.A0G(c40214J5c.A03);
            J62 j62 = c40214J5c.A04;
            C24750yX.A0G(j62, 1);
            try {
                if (AbstractC22356AkH.A0v(A2K(c44871L9k.A00, 1)).equals(j62.A03._promotionId)) {
                    j62.A05.A03();
                    j62.A06.run();
                }
            } catch (Exception e) {
                C273418w.A06(j62.A01).softReport("QPBloksActionHandlerImpl", "Error processing bloks close action", e);
            }
            objA0u = C0Es.A00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            C273418w.A06(c40214J5c.A02).softReport("QPBloksClickListenerImpl", "Error processing close event", thA00);
        }
        return null;
    }

    public static Object A0r(C118825ig c118825ig) {
        Context context = c118825ig.A00;
        if (context == null) {
            return null;
        }
        C48655NEu c48655NEuA00 = BlueModularAuthTicketManagerProvider.A00(context);
        C17700kr c17700kr = C17700kr.A00;
        Integer num = C0RG.A0C;
        C18O.A1L(c17700kr, 1, num);
        NEt nEt = c48655NEuA00.A00;
        if (nEt == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(c48655NEuA00.A01, 1);
        C48643NDz c48643NDzA02 = nEt.A01.isKeyEntry("W3C_PAYMENT_DEVICE_KEYautofill_key") ? c48655NEuA00.A02(num, "W3C_PAYMENT_DEVICE_KEYautofill_key", "MFT_TRUSTED_DEVICE", c17700kr, false) : C48655NEu.A00(c48655NEuA00, num, "MFT_TRUSTED_DEVICE", "W3C_PAYMENT_DEVICE_KEYautofill_key", c17700kr, false);
        return C24750yX.A07(AbstractC165637oT.A0z("type", "SHARED", C18N.A17("pub", c48643NDzA02.A09), C18N.A17("fp", c48643NDzA02.A06)));
    }

    public static Object A0s(C118825ig c118825ig) {
        QuicksilverActivity quicksilverActivity;
        C0M4 c0m4;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        Uri.Builder builderA03 = AbstractC44811L6q.A03(C33651cP.A0K);
        builderA03.appendQueryParameter("intentional_pathing", "true");
        builderA03.appendQueryParameter("pivot", "instant_games");
        builderA03.appendQueryParameter("entry_point", "ARCADE");
        AbstractC10200Or.A0A(context, new Intent("android.intent.action.VIEW", builderA03.build()));
        ComponentCallbacks2 componentCallbacks2A07 = AbstractC44812L6r.A07(context);
        if ((componentCallbacks2A07 instanceof OS9) && (c0m4 = (quicksilverActivity = (QuicksilverActivity) ((OS9) componentCallbacks2A07)).A07) != null) {
            AbstractC44810L6p.A0Q(c0m4).A0M(true);
            QuicksilverActivity.A1K(quicksilverActivity);
        }
        return null;
    }

    public static Object A0t(C118825ig c118825ig, C36624HaZ c36624HaZ, HTZ htz, Object obj) {
        Context context = c118825ig.A00;
        if (context != null) {
            if (C24750yX.areEqual(obj, "SSO_Cache")) {
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
                InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
                AccountManager accountManager = AccountManager.get(context);
                Account[] accountsByType = accountManager.getAccountsByType(C18M.A00(42));
                C24750yX.A0C(accountsByType);
                FXFBAccessLibrarySSOAndRegFlagAppJob fXFBAccessLibrarySSOAndRegFlagAppJob = (FXFBAccessLibrarySSOAndRegFlagAppJob) C272118f.A01(83307);
                for (Account account : accountsByType) {
                    String userData = accountManager.getUserData(account, "sso_data");
                    if (userData != null && userData.length() != 0) {
                        fXFBAccessLibrarySSOAndRegFlagAppJob.A01(fbUserSessionA08, new OJY(account, accountManager, c36624HaZ, interfaceC44543KyPA0B), true);
                    }
                }
            } else if (C24750yX.areEqual(obj, "Device_Library")) {
                InterfaceC44543KyP interfaceC44543KyPA0B2 = htz.A0B();
                String strA0H = htz.A0H();
                if (strA0H == null) {
                    strA0H = "";
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ComponentCallbacks2 componentCallbacks2A04 = C0DE.A04(context);
                if (componentCallbacks2A04 == null) {
                    throw AnonymousClass001.A0L("Cannot get activity from context");
                }
                if (componentCallbacks2A04 instanceof LifecycleOwner) {
                    AbstractC42681u7.A02(null, null, new C29051DmD(context, c36624HaZ, interfaceC44543KyPA0B2, strA0H, arrayListA0t, null), AbstractC22356AkH.A13((LifecycleOwner) componentCallbacks2A04), 3);
                    return null;
                }
            }
        }
        return null;
    }

    public static Object A0u(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Context context = c118825ig.A00;
        if (context != null) {
            InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A00()).A00;
            C24750yX.A0C(interfaceC44543KyP);
            C273418w c273418wA00 = C273318u.A00(49243);
            C37601jo c37601jo = (C37601jo) C272118f.A01(66943);
            C273418w c273418wA002 = C273518x.A00(132398);
            boolean zA1X = C18N.A1X(C37601jo.A00(c37601jo), 36323586394902870L);
            N1W n1w = (N1W) C273418w.A0D(c273418wA002);
            if (zA1X) {
                N7Q.A00(context, n1w, c36624HaZ, interfaceC44543KyP);
                return C0Es.A00;
            }
            n1w.A00(true);
            ((C51p) C273418w.A0D(c273418wA00)).A00(context).AHe(InterfaceC165107nL.A00, new M0m(1, c273418wA002, c36624HaZ, context, interfaceC44543KyP), N7Q.A00);
        }
        return null;
    }

    public static Object A0v(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Context context = c118825ig.A00;
        AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
        if (context != null) {
            FbUserSession fbUserSessionA0K = C18P.A0K();
            HTZ htz = (HTZ) c44871L9k.A02(0);
            String strA0I = htz.A0I();
            long j = htz.getLong(42, 0L);
            String strA0G = htz.A0G();
            if (abstractC36523HXaA01 instanceof LD7) {
                C49591Nr6 c49591Nr6 = new C49591Nr6(context, ((LD7) abstractC36523HXaA01).A02, (N64) AbstractC272018e.A05(100754));
                AbstractC272018e.A05(100149);
                GQ8.A00(fbUserSessionA0K, c49591Nr6, EnumC113315Th.A0Q, strA0G, null, strA0I, j, false, false);
                return null;
            }
        }
        return null;
    }

    public static Object A0w(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        MZB mzb = (MZB) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0250);
        if (mzb == null || !mzb.A00.contains(Integer.valueOf(R.id._name_removed__res_0x7f0b0258))) {
            throw AnonymousClass001.A0P("[BkActionFetchReportingSessionParticipants] Bloks cannot access MSYS data unless explicitly permitted.");
        }
        HTZ htz = (HTZ) c44871L9k.A02(0);
        String string = c44871L9k.A02(1).toString();
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
        FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
        C48038MsY c48038MsY = new C48038MsY(c36624HaZ, interfaceC44543KyPA0A, interfaceC44543KyPA0B);
        C24750yX.A0G(fbUserSessionA00, 0);
        C24750yX.A0G(string, 1);
        C46265LvH c46265LvH = new C46265LvH((C4GJ) C1C7.A02(null, fbUserSessionA00, 16585));
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46265LvH, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new L7O(c46265LvH, mailboxFutureImplA04, string, 8), false);
        L8H.A00(mailboxFutureImplA04, c48038MsY, 7);
        return null;
    }

    public static Object A0x(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws C46676MLe {
        C24750yX.A0K(c44871L9k.A01(), "null cannot be cast to non-null type kotlin.String");
        C24750yX.A0K(c44871L9k.A02(2), "null cannot be cast to non-null type kotlin.String");
        String strA2O = A2O(c44871L9k, 3);
        Object objA02 = c44871L9k.A02(4);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        List list = (List) objA02;
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 5);
        InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 6);
        c44871L9k.A00.get(7);
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        C24750yX.A0J(strA2O, list);
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                String str = C48655NEu.A00(BlueModularAuthTicketManagerProvider.A00(context), C0RG.A00, strA2O, C18O.A0e(), list, true).A03;
                                C24750yX.A0C(str);
                                AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA00, str);
                            } catch (IOException e) {
                                throw new C46676MLe(e);
                            } catch (CertificateException e2) {
                                throw new C46676MLe(e2);
                            }
                        } catch (InstantiationException e3) {
                            throw new C46676MLe(e3);
                        } catch (NoSuchAlgorithmException e4) {
                            throw new C46676MLe(e4);
                        }
                    } catch (IllegalAccessException e5) {
                        throw new C46676MLe(e5);
                    } catch (KeyStoreException e6) {
                        throw new C46676MLe(e6);
                    }
                } catch (NoSuchMethodException e7) {
                    throw new C46676MLe(e7);
                } catch (InvocationTargetException e8) {
                    throw new C46676MLe(e8);
                }
            } catch (InvalidAlgorithmParameterException e9) {
                throw new C46676MLe(e9);
            } catch (NoSuchProviderException e10) {
                throw new C46676MLe(e10);
            }
        } catch (C46676MLe e11) {
            AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA002, C18O.A0x("exception", e11.toString()));
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0y(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        boolean z;
        boolean z2;
        AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
        C273418w c273418wA00 = C273318u.A00(131714);
        HTZ htz = (HTZ) c44871L9k.A02(0);
        List list = c44871L9k.A00;
        Map map = (Map) list.get(1);
        HTZ htz2 = (HTZ) list.get(2);
        List list2 = (List) list.get(3);
        Object obj = null;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                HTZ htz3 = (HTZ) next;
                C24750yX.A0G(htz3, 0);
                if (htz3.A05 == 15821) {
                    obj = next;
                    break;
                }
            }
            HTZ htz4 = (HTZ) obj;
            if (htz4 != null) {
                z = htz4.getBoolean(36, true);
                z2 = htz4.getBoolean(40, false);
            } else {
                z = true;
                z2 = false;
            }
        }
        String string = htz.getString(35);
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractMap abstractMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Map mapA2U = A2U(c36624HaZ, htz2, 35);
        AbstractMap abstractMapA02 = LDT.A02(map);
        if (abstractMapA02 != null) {
            abstractMapA10 = abstractMapA02;
        }
        C24750yX.A0F(mapA2U);
        Iterator itA12 = AnonymousClass001.A12(mapA2U);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            C24750yX.A0C(key);
            Object value = entryA13.getValue();
            C24750yX.A0C(value);
            linkedHashMapA10.put(key, value);
        }
        A2Y(new C48960Ne6(abstractC36523HXaA01, new C46106LqV(null, null, string, null, abstractMapA10, linkedHashMapA10, 719983200, false), c273418wA00, z2, z), c118825ig);
        return null;
    }

    public static Object A0z(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 0);
        List list = c44871L9k.A00;
        InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 1);
        Object objA02 = c44871L9k.A02(2);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        int color = Color.parseColor((String) objA02);
        int color2 = Color.parseColor(A2O(c44871L9k, 3));
        Object objA022 = c44871L9k.A02(4);
        C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Number");
        float fA00 = C18N.A00(objA022);
        TimeInterpolator timeInterpolator = (TimeInterpolator) list.get(5);
        C36951Hg1 c36951Hg1 = new C36951Hg1();
        c36951Hg1.setIntValues(color, color2);
        c36951Hg1.setEvaluator(new ArgbEvaluator());
        c36951Hg1.setDuration((long) (fA00 * C36952Hg2.A00));
        c36951Hg1.setInterpolator(timeInterpolator);
        c36951Hg1.addUpdateListener(new LF5(interfaceC44543KyPA00, c36624HaZ, 1));
        if (interfaceC44543KyPA0K != null) {
            C36952Hg2.A05(c36951Hg1, c118825ig, c36624HaZ, interfaceC44543KyPA0K);
        }
        return c36951Hg1;
    }

    public static Object A10(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        List list = c44871L9k.A00;
        HTZ htz = (HTZ) AbstractC93744aC.A0g(list, 0);
        HTZ htz2 = (HTZ) AbstractC93744aC.A0g(list, 1);
        Object obj = list.get(2);
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
        String strA04 = LFN.A04(htz);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        HashMap mapA02 = LDT.A02((Map) obj);
        c03gA0x.element = mapA02;
        if (mapA02 == null) {
            c03gA0x.element = AnonymousClass001.A0w();
        }
        HTZ htzA0F = A0F(htz);
        A2Z(new C48961Ne7(c36624HaZ, htz, htz2, htzA0F != null ? MaC.A00(A2M(htzA0F, "none")) : C0RG.A0N, strA04, c03gA0x), c118825ig);
        return null;
    }

    public static Object A11(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k, Object obj) {
        LBO lbo = (LBO) c118825ig.A00(R.id._name_removed__res_0x7f0b0257);
        if (obj instanceof LD7) {
            List list = c44871L9k.A00;
            String str = (String) AbstractC93744aC.A0g(list, 3);
            long jA07 = AnonymousClass001.A07(A2K(list, 5));
            String str2 = (String) AbstractC93744aC.A0g(list, 8);
            String str3 = (String) AbstractC93744aC.A0g(list, 10);
            String str4 = (String) AbstractC93744aC.A0g(list, 11);
            InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 12);
            InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 13);
            InterfaceC44543KyP interfaceC44543KyPA003 = LDQ.A00(c44871L9k, 14);
            InterfaceC44543KyP interfaceC44543KyPA004 = LDQ.A00(c44871L9k, 15);
            C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 16585);
            String strValueOf = String.valueOf(jA07);
            AbstractC48532N8z.A00(c4gj, lbo);
            Lv5 lv5 = new Lv5(c4gj, lbo, c36624HaZ, interfaceC44543KyPA003, interfaceC44543KyPA004, interfaceC44543KyPA002, interfaceC44543KyPA00, strValueOf);
            Map map = lbo.A00;
            map.put("AcceptRequestArmadilloImplementation", lv5);
            AbstractC63362tn abstractC63362tn = (AbstractC63362tn) map.get("AcceptRequestArmadilloImplementation");
            if (abstractC63362tn != null) {
                AbstractC45281yp.A00(abstractC63362tn, c4gj);
            }
            C46264LvG c46264LvG = new C46264LvG(c4gj);
            Long lA0c = C18O.A0c(str);
            Long lA0c2 = C18O.A0c(str2);
            L7P l7p = new L7P(c4gj, lbo, 16);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46264LvG);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, l7p);
            if (!interfaceExecutorC879147rA0I.CtE(new NsV(mailboxFutureImplA06, c46264LvG, lA0c, lA0c2, strValueOf, str3, str4, 0))) {
                mailboxFutureImplA06.A08();
            }
        }
        return null;
    }

    public static Object A12(C118825ig c118825ig, C36624HaZ c36624HaZ, C44871L9k c44871L9k, Object obj) {
        Context context = c118825ig.A00;
        if (context == null) {
            return null;
        }
        C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        C03R c03rA17 = C18N.A17("flow_type", objA02);
        Object objA022 = c44871L9k.A02(1);
        C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
        Map mapA0y = AbstractC93754aD.A0y("flow_name", objA022, c03rA17);
        C24750yX.A0K(mapA0y, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
        Map mapA0z = AbstractC165637oT.A0z("offline_experiment_group", "caa_iteration_v3_perf_msg_6", C18N.A17("flow_info", AbstractC44811L6q.A0j(mapA0y)), C18N.A17("device_id", AbstractC44810L6p.A0j(c30851Pw)));
        HXU.A00(context);
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num = C0RG.A0C;
        EnumEntries enumEntries = LFq.A01;
        EnumEntries enumEntries2 = EnumC44982LFw.A01;
        LG4 lg4A03 = L7U.A03(mja, mj6, num);
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A07 = lg4A03;
        Integer numValueOf = Integer.valueOf(R.anim._name_removed__res_0x7f010018);
        Integer numValueOf2 = Integer.valueOf(R.anim._name_removed__res_0x7f01001d);
        c48198Mvn.A08 = numValueOf;
        c48198Mvn.A09 = numValueOf2;
        C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
        if (obj instanceof LD7) {
            FragmentActivity activity = ((LD7) obj).A01.getActivity();
            if (activity != null) {
                activity.finish();
            }
            C18N.A1I(C18P.A0W().edit(), AbstractC37941kT.A0D, false);
            AbstractC48517N8k.A00.A02(activity, context, AbstractC93764aE.A08(context), c36624HaZ, null, null);
        }
        HashMap mapA01 = C3K5.A01(mapA0z);
        L7Y.A03(context, c49946O5f, "com.bloks.www.bloks.caa.reg.transition", AnonymousClass001.A0t(), AnonymousClass001.A0w(), C05A.A0E(), mapA01);
        return null;
    }

    public static Object A13(C118825ig c118825ig, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        AbstractMap abstractMap;
        AbstractMap abstractMap2;
        Object objValueOf;
        String str;
        if (c118825ig.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        C48691NKs c48691NKs = (C48691NKs) AbstractC272018e.A05(131599);
        AtomicReference atomicReference = C48691NKs.A05;
        if (atomicReference.get() == null) {
            ReentrantLock reentrantLock = C48691NKs.A06;
            reentrantLock.lock();
            try {
                if (atomicReference.get() == null) {
                    atomicReference.set(C48691NKs.A00(c48691NKs));
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        Map map = (Map) atomicReference.get();
        HashMap mapA0w = AnonymousClass001.A0w();
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                if (!mapA0w.containsKey(key)) {
                    mapA0w.put(key, AnonymousClass001.A0w());
                }
                Iterator itA122 = AnonymousClass001.A12((Map) entryA13.getValue());
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    Object key2 = entryA132.getKey();
                    int i = ((C78023jr) entryA132.getValue()).A06;
                    long jA00 = ((C78023jr) entryA132.getValue()).A00();
                    AbstractMap abstractMap3 = (AbstractMap) mapA0w.get(key);
                    if (abstractMap3 != null) {
                        abstractMap3.put(key2, AnonymousClass001.A0w());
                    }
                    if (i == 1) {
                        AbstractMap abstractMap4 = (AbstractMap) mapA0w.get(key);
                        if (abstractMap4 != null && (abstractMap2 = (AbstractMap) abstractMap4.get(key2)) != null) {
                            objValueOf = Boolean.valueOf(((C70473Ld) C273418w.A0D(c48691NKs.A04)).A08(jA00));
                            str = "bln";
                            abstractMap2.put(str, objValueOf);
                        }
                    } else if (i == 2) {
                        AbstractMap abstractMap5 = (AbstractMap) mapA0w.get(key);
                        if (abstractMap5 != null && (abstractMap2 = (AbstractMap) abstractMap5.get(key2)) != null) {
                            objValueOf = Long.valueOf(((C70473Ld) C273418w.A0D(c48691NKs.A04)).A04(jA00));
                            str = "i64";
                            abstractMap2.put(str, objValueOf);
                        }
                    } else if (i == 3) {
                        AbstractMap abstractMap6 = (AbstractMap) mapA0w.get(key);
                        if (abstractMap6 != null && (abstractMap2 = (AbstractMap) abstractMap6.get(key2)) != null) {
                            objValueOf = ((C70473Ld) C273418w.A0D(c48691NKs.A04)).A06(jA00);
                            str = "str";
                            abstractMap2.put(str, objValueOf);
                        }
                    } else if (i == 4 && (abstractMap = (AbstractMap) mapA0w.get(key)) != null && (abstractMap2 = (AbstractMap) abstractMap.get(key2)) != null) {
                        objValueOf = Double.valueOf(((C70473Ld) C273418w.A0D(c48691NKs.A04)).A02(jA00));
                        str = "dbl";
                        abstractMap2.put(str, objValueOf);
                    }
                }
            }
        }
        AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP);
        return mapA0w;
    }

    public static Object A14(C118825ig c118825ig, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        if (c118825ig.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        C48691NKs c48691NKs = (C48691NKs) AbstractC272018e.A05(131599);
        C94744c8 c94744c8 = new C94744c8();
        c94744c8.A02 = C0RG.A0C;
        c94744c8.A03 = true;
        c94744c8.A00 = 5000;
        C0M4 c0m4 = c48691NKs.A03.A00;
        if (!((C49Q) c0m4.get()).Axm().updateConfigs(c94744c8)) {
            AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP);
            return null;
        }
        C48691NKs.A05.set(C48691NKs.A00(c48691NKs));
        InterfaceC09560Li interfaceC09560Li = ((C70473Ld) C273418w.A0D(c48691NKs.A04)).A00;
        if (interfaceC09560Li != null) {
            interfaceC09560Li.removeAllOverrides();
        }
        ((C49Q) c0m4.get()).Axm().clearOverrides();
        AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP2);
        return null;
    }

    public static Object A15(C118825ig c118825ig, HTZ htz, HTZ htz2, C44871L9k c44871L9k) throws NumberFormatException {
        String str;
        C27832D8p c27832D8p = (C27832D8p) AbstractC22353AkE.A0s(htz, c118825ig);
        View viewA05 = htz2.A05(c118825ig);
        if (viewA05 == null) {
            str = "Error getting child view";
        } else {
            View viewA052 = htz.A05(c118825ig);
            if (viewA052 != null) {
                List list = c44871L9k.A00;
                Float fA0O = A0O(list.get(2), viewA052.getWidth());
                Float fA0O2 = A0O(list.get(3), viewA052.getHeight());
                Number number = (Number) list.get(4);
                Number number2 = (Number) list.get(5);
                if (fA0O != null) {
                    viewA05.setTranslationX(fA0O.floatValue());
                }
                if (fA0O2 != null) {
                    viewA05.setTranslationY(fA0O2.floatValue());
                }
                if (number != null) {
                    viewA05.setRotation(number.floatValue());
                }
                if (number2 != null) {
                    viewA05.setScaleX(number2.floatValue());
                    viewA05.setScaleY(number2.floatValue());
                }
                c27832D8p.A02(viewA05);
                return null;
            }
            str = "Error getting interactive container view";
        }
        AbstractC36971HgL.A02("AvatarexpressionsTransformAvatarExpressionsInteractiveContainerChild", str);
        return null;
    }

    public static Object A16(C118825ig c118825ig, C44871L9k c44871L9k) {
        Context context = c118825ig.A00;
        if (context == null) {
            return null;
        }
        HTZ htzA0G = A0G(c44871L9k, 0);
        C24750yX.A0G(htzA0G, 0);
        String strA0H = htzA0G.A0H();
        if (strA0H == null) {
            throw AnonymousClass001.A0O();
        }
        EnumEntries enumEntries = EnumC44982LFw.A01;
        EnumC44982LFw enumC44982LFwA00 = AbstractC44983LFx.A00(strA0H);
        long jAp7 = (long) (htzA0G.Ap7(35, 0.0f) * C36952Hg2.A00);
        Object objA01 = HTZ.A01(htzA0G, 36);
        Interpolator interpolator = objA01 instanceof Interpolator ? (Interpolator) objA01 : null;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        valueAnimatorOfFloat.setDuration(jAp7);
        valueAnimatorOfFloat.addListener(new LGX(context, interpolator, enumC44982LFwA00, jAp7));
        return valueAnimatorOfFloat;
    }

    public static Object A17(C118825ig c118825ig, C44871L9k c44871L9k) {
        C2ON c2on;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        HTZ htz = (HTZ) AbstractC44810L6p.A0e(c44871L9k, 1);
        long j = htz.getLong(35, 0L);
        String strA2M = A2M(htz, null);
        C24750yX.A0C(strA2M);
        List listAwH = htz.AwH(38);
        C24750yX.A0C(listAwH);
        Long lValueOf = htz.A0L(40) ? Long.valueOf(htz.getLong(40, 0L)) : null;
        boolean z = htz.A0L(41) ? htz.getBoolean(41, false) : false;
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        InterfaceC44480KxM interfaceC44480KxM = c118825ig.A02;
        C24750yX.A0K(interfaceC44480KxM, "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.host.MSGBloksFragmentHost");
        LD7 ld7 = (LD7) interfaceC44480KxM;
        if (ld7 != null) {
            InterfaceC875145m interfaceC875145mA02 = ld7.A02();
            C0X0 c0x0 = ld7.A02;
            if (interfaceC875145mA02 != null) {
                if (lValueOf != null) {
                    C2ON[] c2onArrValues = C2ON.values();
                    int length = c2onArrValues.length;
                    for (int i = 0; i < length; i++) {
                        c2on = c2onArrValues[i];
                        if (C24750yX.areEqual(Long.valueOf(c2on.mValue), lValueOf)) {
                            break;
                        }
                    }
                    c2on = null;
                } else {
                    c2on = null;
                }
                C07 c07 = new C07(context, c0x0, c2on, fbUserSessionA08, interfaceC875145mA02, (E9H) null, (D9J) null, "listenerKey", "fragmentTag");
                C271818c c271818cA00 = C271818c.A00(67762);
                if (z) {
                    c271818cA00.get();
                    if (C18N.A1X(AbstractC93734aB.A0o(c07.A02, 0), 72342406204695294L)) {
                        Context context2 = c07.A00;
                        AbstractC22359AkK.A16(context2, AbstractC26276Cal.A00(context2, EnumC25904CJc.A02, null, j));
                        return null;
                    }
                }
                Context context3 = c07.A00;
                DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(context3);
                dialogC37896Hzm.A04(context3.getString(2132023201));
                dialogC37896Hzm.setCancelable(false);
                dialogC37896Hzm.A05(true);
                dialogC37896Hzm.A03 = 0;
                Handler handlerA09 = AnonymousClass001.A09();
                O8B o8b = new O8B(dialogC37896Hzm);
                c271818cA00.get();
                FbUserSession fbUserSession = c07.A02;
                handlerA09.postDelayed(o8b, C18N.A0B(AbstractC93734aB.A0o(fbUserSession, 0), 72623881181267443L));
                C0K4 c0k4 = c07.A0A;
                C81093pf c81093pf = (C81093pf) c0k4.getValue();
                AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c07.A05;
                String strValueOf = String.valueOf(aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null);
                String strValueOf2 = String.valueOf(j);
                c81093pf.A0H(strValueOf, strValueOf2, false);
                ((C81093pf) c0k4.getValue()).A0G(AbstractC22351AkC.A00(48), strValueOf2);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65769);
                ArrayList arrayListA1R = AnonymousClass177.A1R(listAwH);
                Iterator it = listAwH.iterator();
                while (it.hasNext()) {
                    C18N.A1R(arrayListA1R, Long.parseLong(AnonymousClass001.A0h(it)));
                }
                ECH.A0d(c07.A04).A08(new B6I(handlerA09, dialogC37896Hzm, c07, j), AbstractC22351AkC.A00(507), new CallableC55036RXy(c273418wA02, ImmutableList.copyOf((Collection) arrayListA1R), strA2M, 0, j));
                return null;
            }
        }
        return null;
    }

    public static Object A18(C118825ig c118825ig, C44871L9k c44871L9k) {
        String string;
        C2ON c2on;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        HTZ htz = (HTZ) AbstractC44810L6p.A0e(c44871L9k, 1);
        long j = htz.getLong(35, 0L);
        Long lValueOf = htz.A0L(36) ? Long.valueOf(htz.getLong(36, 0L)) : null;
        if (htz.A0L(36)) {
            string = htz.getString(36);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        String strA11 = htz.A0L(38) ? AbstractC22357AkI.A11(htz, "", 38) : null;
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        InterfaceC44480KxM interfaceC44480KxM = c118825ig.A02;
        C24750yX.A0K(interfaceC44480KxM, "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.host.MSGBloksFragmentHost");
        LD7 ld7 = (LD7) interfaceC44480KxM;
        if (ld7 != null) {
            InterfaceC875145m interfaceC875145mA02 = ld7.A02();
            C0X0 c0x0 = ld7.A02;
            if (interfaceC875145mA02 != null) {
                if (lValueOf != null) {
                    C2ON[] c2onArrValues = C2ON.values();
                    int length = c2onArrValues.length;
                    for (int i = 0; i < length; i++) {
                        c2on = c2onArrValues[i];
                        if (C24750yX.areEqual(Long.valueOf(c2on.mValue), lValueOf)) {
                            break;
                        }
                    }
                    c2on = null;
                } else {
                    c2on = null;
                }
                new C07(context, c0x0, c2on, fbUserSessionA08, interfaceC875145mA02, (E9H) null, (D9J) null, "listenerKey", "fragmentTag").A00(j, string, strA11);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A19(C118825ig c118825ig, C44871L9k c44871L9k) {
        boolean z;
        O16 o16;
        NFV nfv = null;
        Context context = c118825ig.A00;
        if (context == null) {
            return null;
        }
        C48403N2z c48403N2z = (C48403N2z) AbstractC272018e.A05(98685);
        boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(0));
        if (zA01) {
            c48403N2z.A01(true);
        } else {
            c48403N2z.A01(false);
            try {
                NFV nfv2 = new NFV();
                NFV.A01(context, nfv2);
                C02P c02p = ((C02S) C273418w.A0D(nfv2.A01)).A02;
                C02P c02p2 = C02P.A0Q;
                FbUserSession fbUserSession = (FbUserSession) nfv2.A0D.getValue();
                if (c02p == c02p2) {
                    C24750yX.A0G(fbUserSession, 1);
                    O17 o17 = new O17();
                    o17.A00 = fbUserSession;
                    o16 = o17;
                } else {
                    C24750yX.A0G(fbUserSession, 1);
                    O16 o162 = new O16();
                    o162.A00 = fbUserSession;
                    o16 = o162;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nfv2.A02 = o16;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                z = true;
                nfv = nfv2;
                nfv2.A0B.getValue();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } catch (Exception e) {
                C18960nH.A0R("XCCU", e, "Failed to create DeviceContactsUpdater");
                z = false;
            }
            if (z) {
                O1B o1b = (O1B) ((OZJ) nfv.A06.getValue());
                String str = o1b.A01;
                C24750yX.A0G(str, 0);
                try {
                    AbstractC44811L6q.A1O(str);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                C48327MzM c48327MzM = o1b.A00;
                c48327MzM.A00(o1b.A03);
                c48327MzM.A00(o1b.A02);
            }
        }
        return Boolean.valueOf(zA01);
    }

    public static Object A1A(C118825ig c118825ig, C44871L9k c44871L9k) {
        View view;
        Object objA00 = c44871L9k.A00();
        C24750yX.A0C(objA00);
        HTZ htz = (HTZ) objA00;
        if (htz.A05 != 16444) {
            AbstractC36971HgL.A02(AbstractC56223RyW.A00(113), "Signature called with invalid model.");
            return null;
        }
        C27298CsD c27298CsD = (C27298CsD) AbstractC22353AkE.A0s(htz, c118825ig);
        if (!((CX8) c27298CsD.A04.getValue()).A00.isShowing() && !((CX8) c27298CsD.A04.getValue()).A04 && (view = c27298CsD.A00) != null) {
            CX8 cx8 = (CX8) c27298CsD.A04.getValue();
            C43772Kku c43772Kku = new C43772Kku(19, c27298CsD, htz);
            C2IB c2ibA01 = ((D4X) cx8.A03.getValue()).A01(view, htz);
            if (c2ibA01 != null) {
                C23059AwH c23059AwH = cx8.A00;
                View contentView = c23059AwH.getContentView();
                C24750yX.A0K(contentView, AbstractC22351AkC.A00(658));
                ((AbstractC36581HZq) contentView).D40(c2ibA01);
                c43772Kku.invoke(c23059AwH);
            }
            C27298CsD.A00(c27298CsD, htz, true, true);
        }
        return null;
    }

    public static Object A1B(C118825ig c118825ig, C44871L9k c44871L9k) {
        C36595Ha6 c36595Ha6;
        InterfaceC44485KxR interfaceC44485KxRA05 = HYL.A05(c118825ig, "media_store");
        if (!(interfaceC44485KxRA05 instanceof C36595Ha6) || (c36595Ha6 = (C36595Ha6) interfaceC44485KxRA05) == null) {
            AbstractC36971HgL.A02(AbstractC56223RyW.A00(110), "Failed to load media: MediaStore data module is not found.");
            return null;
        }
        Object objA00 = c44871L9k.A00();
        AbstractC44810L6p.A1J(objA00);
        String str = (String) objA00;
        List list = c44871L9k.A00;
        List list2 = (List) list.get(1);
        String strA0i = AbstractC44811L6q.A0i(list, 2);
        Number number = (Number) list.get(3);
        String strA0i2 = AbstractC44811L6q.A0i(list, 4);
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
        C24750yX.A0G(str, 1);
        c36595Ha6.A02.execute(new KZZ(context, c36595Ha6, numValueOf, strA0i, strA0i2, str, list2));
        return null;
    }

    public static Object A1C(C118825ig c118825ig, C44871L9k c44871L9k) {
        Context context = c118825ig.A00;
        if (context != null) {
            C9T2 c9t2 = (C9T2) AbstractC29061Hl.A06(AbstractC93764aE.A08(context), 69396);
            Object objA02 = c44871L9k.A02(0);
            C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.Number");
            long jA07 = AnonymousClass001.A07(objA02);
            Object objA01 = c44871L9k.A01();
            C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean>");
            InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
            Iterator itA12 = AnonymousClass001.A12((Map) objA01);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String str = (String) entryA13.getKey();
                if (AnonymousClass001.A1U(entryA13.getValue())) {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(interfaceC17960lNA0P.now());
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c9t2, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new NsK(mailboxFutureImplA04, c9t2, str, jA07, seconds, jA07), false);
                }
            }
        }
        return null;
    }

    public static Object A1D(C118825ig c118825ig, C44871L9k c44871L9k) {
        Object objA00 = c44871L9k.A00();
        C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.Number");
        float fA00 = C18N.A00(objA00);
        Object objA02 = c44871L9k.A02(1);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.collections.List<android.animation.Animator>");
        List list = (List) objA02;
        long j = (long) (fA00 * C36952Hg2.A00);
        C24750yX.A0G(list, 1);
        A2a(c118825ig, list);
        if (list.size() == 1) {
            return AbstractC12100Xa.A0U(list);
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            Animator animator = (Animator) obj;
            HYL.A08(animator, c118825ig);
            C36952Hg2.A03(animator, i * j);
            i = i2;
        }
        return new C36956Hg6(C0RG.A0C, list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1E(C118825ig c118825ig, String str) {
        Intent intentA0E;
        switch (str.hashCode()) {
            case -1187939666:
                if (!str.equals("Unified Launcher")) {
                    intentA0E = null;
                    break;
                } else {
                    intentA0E = C18N.A0E(c118825ig != null ? c118825ig.A00 : null, FXPFDebugActivity.class);
                    break;
                }
            case 385322225:
                if (str.equals("Device Library")) {
                    intentA0E = C18N.A0E(c118825ig != null ? c118825ig.A00 : null, FXPFDeviceLibraryDebugFragment.class);
                    break;
                }
                break;
            case 512698919:
                if (str.equals("Linkage Cache")) {
                    intentA0E = C18N.A0E(c118825ig != null ? c118825ig.A00 : null, FXPFLinkageCacheDebugFragment.class);
                    break;
                }
                break;
            case 1521954327:
                if (str.equals("Service Cache")) {
                    intentA0E = C18N.A0E(c118825ig != null ? c118825ig.A00 : null, FXPFServiceCacheDebugFragment.class);
                    break;
                }
                break;
        }
        C18O.A0M().A0B(c118825ig != null ? c118825ig.A00 : null, intentA0E);
        return null;
    }

    public static Object A1F(LBM lbm, C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i, boolean z) {
        return A0U(z ? 1 : 0, c36624HaZ, c44871L9k, i, lbm);
    }

    public static Object A1G(C36624HaZ c36624HaZ) {
        AbstractC44953LDy.A01(c36624HaZ);
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:151:0x006c
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x011e A[EDGE_INSN: B:231:0x011e->B:197:0x011e BREAK  A[LOOP:0: B:151:0x006c->B:169:0x009f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.Object A1H(p000X.C36624HaZ r13, p000X.L02 r14, java.lang.String r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.LBM.A1H(X.HaZ, X.L02, java.lang.String, java.lang.String):java.lang.Object");
    }

    public static Object A1I(C36624HaZ c36624HaZ, C118825ig c118825ig, InterfaceC44543KyP interfaceC44543KyP, String str) {
        Context context = c118825ig.A00;
        if (context == null) {
            return null;
        }
        C37951kU c37951kU = new C37951kU();
        C24750yX.A0G(str, 0);
        C37951kU.A00(c37951kU);
        C48c c48cEdit = C37951kU.A00(c37951kU).edit();
        c48cEdit.Co4(C18O.A0K(AbstractC37961kV.A01, str));
        c48cEdit.commit();
        if (!((C4MQ) C273418w.A0D(c37951kU.A02)).Ac4(18311670375996323L)) {
            ((C41796Jnj) C273418w.A0D(c37951kU.A00)).A01(C0RG.A06);
            AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A0N), new C22550AnU(context, str, null, 26), AbstractC93754aD.A10(), 2);
        }
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C24750yX.A0G(fbSharedPreferencesA0W, 0);
        if (!AbstractC18130li.A0Q(str)) {
            String strValueOf = String.valueOf(C18P.A0P().now());
            C48c c48cEdit2 = fbSharedPreferencesA0W.edit();
            c48cEdit2.CkF(C18O.A0K(AbstractC37941kT.A02, str), strValueOf);
            c48cEdit2.commitImmediately();
        }
        AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP, C0Es.A00, 0);
        return null;
    }

    public static Object A1J(C36624HaZ c36624HaZ, C118825ig c118825ig, String str, HTZ htz) throws NumberFormatException {
        String strA11 = AbstractC22357AkI.A11(htz, "", 40);
        String strA2M = A2M(htz, "");
        String strA112 = AbstractC22357AkI.A11(htz, "", 35);
        String strA113 = AbstractC22357AkI.A11(htz, "", 44);
        String strA114 = AbstractC22357AkI.A11(htz, "", 45);
        String strA115 = AbstractC22357AkI.A11(htz, "", 43);
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(42);
        String strA00 = C18M.A00(129);
        List listA1H = AbstractC16250gj.A1H(strA00, "COMMUNITY_SUBTHREAD", "CM_BROADCAST_CHAT");
        if (!(listA1H instanceof Collection) || !listA1H.isEmpty()) {
            Iterator it = listA1H.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (strA0h != null && strA0h.equalsIgnoreCase(strA114)) {
                    MessagePickerPageData messagePickerPageData = new MessagePickerPageData(str, strA113, strA2M, strA112);
                    LD7 ld7 = (LD7) c118825ig.A02;
                    C27261CrZ c27261CrZ = new C27261CrZ(c36624HaZ, interfaceC44543KyPAnO, strA11, strA115);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("thread_id", strA11);
                    bundleA0G.putString("thread_type", strA114);
                    bundleA0G.putParcelable(AbstractC165597oP.A00(635), messagePickerPageData);
                    boolean zEqualsIgnoreCase = strA00.equalsIgnoreCase(strA114);
                    long j = Long.parseLong(strA11);
                    ThreadKey threadKeyA05 = zEqualsIgnoreCase ? ThreadKey.A05(j) : ThreadKey.A0A(j);
                    C24750yX.A0F(threadKeyA05);
                    bundleA0G.putParcelable(C18M.A00(589), C5NS.A00(threadKeyA05));
                    MessagePickerFragment messagePickerFragment = new MessagePickerFragment();
                    messagePickerFragment.setArguments(bundleA0G);
                    messagePickerFragment.A01 = c27261CrZ;
                    messagePickerFragment.A0x(ld7.A02, "BKBloksActionMwbOpenMessageSelectionScreenImpl");
                    return null;
                }
            }
        }
        return null;
    }

    public static Object A1K(C36624HaZ c36624HaZ, HTZ htz, String str) {
        String strA0H = htz.A0H();
        if (strA0H == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        List listAwH = htz.AwH(40);
        if (listAwH == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String string = htz.getString(43);
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i = htz.getInt(42, 0);
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
        FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
        Integer numValueOf = Integer.valueOf(i);
        C35166Glg c35166Glg = new C35166Glg(c36624HaZ, interfaceC44543KyPA0A, interfaceC44543KyPA0B);
        C24750yX.A0G(fbUserSessionA00, 0);
        C46265LvH c46265LvH = new C46265LvH((C4GJ) C1C7.A02(null, fbUserSessionA00, 16585));
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46265LvH, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new NsV(numValueOf, c46265LvH, listAwH, mailboxFutureImplA04, string, str, strA0H, 1), false);
        mailboxFutureImplA04.addResultCallback(new ECr(c35166Glg, 35));
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x009f, code lost:
    
        if (p000X.AbstractC18130li.A0V(r1, "image", false) != false) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1L(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        C273418w c273418wA00 = C273318u.A00(115547);
        List list = c44871L9k.A00;
        String str = (String) A2K(list, 0);
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 1);
        InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 2);
        String strA0i = AbstractC44811L6q.A0i(list, 3);
        C44899LBa c44899LBa = C44899LBa.A01;
        Uri uriA01 = AbstractC44900LBb.A01(AbstractC93734aB.A0F(str), true);
        if (C18N.A1X(C1CO.A08(), 36322744580722014L)) {
            String strA03 = C24750yX.A03(uriA01);
            if (!C18P.A1Z(AbstractC47606MlB.A02)) {
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(strA03);
                if (fileExtensionFromUrl != null) {
                    String strA0h = AbstractC44811L6q.A0h(fileExtensionFromUrl);
                    if (strA0h != null) {
                        if (MimeTypeMap.getSingleton().hasMimeType(strA0h)) {
                        }
                    }
                }
                throw new SecurityException("Non photo file type can not be uploaded");
            }
            if (!C24750yX.A0W("content://", 1, C24750yX.A04(strA03)) || C18P.A1Z(AbstractC47606MlB.A01)) {
                C0MD c0md = new C0MD();
                c0md.A0H(strA03);
                c0md.A0D(C273418w.A03(AbstractC47606MlB.A00));
                c0md.A0I("image/");
                c0md.A0A();
                try {
                    File fileAZS = ((C46H) C272118f.A01(131136)).AZS(162190293);
                    if (fileAZS.exists()) {
                        C03b c03bA01 = AnonymousClass016.A01(new L72(fileAZS, 21));
                        if (C24750yX.A0W("file://", 1, AbstractC93754aD.A0u(Locale.US, strA03))) {
                            try {
                                C0MD c0md2 = new C0MD();
                                c0md2.A0G((AbstractC16970jQ) c03bA01.getValue(), new URI(strA03));
                                c0md2.A0A();
                            } catch (URISyntaxException unused) {
                            }
                        } else {
                            C0MD c0md3 = new C0MD();
                            c0md3.A0F((AbstractC16970jQ) c03bA01.getValue(), strA03, false);
                            c0md3.A0A();
                        }
                        throw new SecurityException("Sensitive e2ee file path detected");
                    }
                } catch (SecurityException unused2) {
                }
            }
            throw new SecurityException("Non photo file type can not be uploaded");
        }
        C5VS c5vs = new C5VS();
        c5vs.A03(uriA01);
        c5vs.A07((list.size() < 5 || !C24750yX.areEqual(list.get(4), "message_image")) ? C5VO.A08 : C5VO.A0G);
        c5vs.A12 = strA0i;
        C1E6.A0E(new O54(0, c36624HaZ, interfaceC44543KyPA0K, interfaceC44543KyPA00, c273418wA00), ((HRG) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 132652)).DCr(new MediaResource(c5vs)), AbstractC93734aB.A1F(16421));
        return null;
    }

    public static final Object A1M(C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws IOException {
        PeF peFValueOf;
        PeF peFValueOf2;
        C118825ig c118825ig = c36624HaZ.A03;
        FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(c118825ig != null ? c118825ig.A00 : null);
        if (fbFragmentActivityA0K == null) {
            return null;
        }
        List list = c44871L9k.A00;
        String strA0i = AbstractC44811L6q.A0i(list, 3);
        Object obj = list.get(1);
        String strValueOf = String.valueOf(obj instanceof Number ? AnonymousClass001.A07(obj) : 0L);
        SmartCaptureLogger smartCaptureLogger = (SmartCaptureLogger) AbstractC272018e.A07(fbFragmentActivityA0K, 132490);
        Parcelable.Creator creator = CommonLoggingFields.CREATOR;
        Pf7 pf7 = Pf7.A02;
        C24750yX.A0F(strA0i);
        smartCaptureLogger.setCommonFields(new CommonLoggingFields(pf7, "v2_id", strA0i, strValueOf, null, strValueOf));
        QRL qrl = (QRL) AbstractC272018e.A07(fbFragmentActivityA0K, 132822);
        qrl.A02 = fbFragmentActivityA0K;
        L9S l9sA0F = AbstractC44814L6t.A0F();
        Object objA02 = c44871L9k.A02(2);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA02;
        if (str == null) {
            peFValueOf = PeF.A00;
        } else {
            try {
                peFValueOf = PeF.valueOf(str);
            } catch (IllegalArgumentException unused) {
                peFValueOf = PeF.A00;
            }
        }
        C18O.A1L(l9sA0F, 2, peFValueOf);
        AbstractC93754aD.A13(fbFragmentActivityA0K);
        String strA2L = A2L(l9sA0F, "FRONT");
        C24750yX.A0G(strA2L, 0);
        qrl.A0C = strA2L;
        if (peFValueOf == PeF.A04) {
            String strA2L2 = A2L(l9sA0F, "BACK");
            C24750yX.A0G(strA2L2, 0);
            qrl.A0B = strA2L2;
        }
        smartCaptureLogger.logEvent("bloks_action_called");
        try {
            Object obj2 = list.get(1);
            long jA07 = obj2 instanceof Number ? AnonymousClass001.A07(obj2) : 0L;
            String strA2O = A2O(c44871L9k, 2);
            if (strA2O == null) {
                peFValueOf2 = PeF.A00;
            } else {
                try {
                    peFValueOf2 = PeF.valueOf(strA2O);
                } catch (IllegalArgumentException unused2) {
                    peFValueOf2 = PeF.A00;
                }
            }
            String strA0i2 = AbstractC44811L6q.A0i(list, 3);
            InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 4);
            InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 5);
            HTZ htz = (HTZ) c44871L9k.A02(6);
            C24750yX.A0F(htz);
            C24750yX.A0G(htz, 0);
            boolean z = htz.getBoolean(35, true);
            boolean z2 = htz.getBoolean(38, false);
            boolean z3 = htz.getBoolean(36, false);
            String string = htz.getString(44);
            boolean z4 = htz.getBoolean(45, false);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            SparseArray sparseArray = htz.A06;
            int size = sparseArray.size();
            SparseArray sparseArray2 = (SparseArray) htz.A07.A00();
            int size2 = sparseArray2.size() + size;
            int i = 0;
            while (true) {
                if (i < size2) {
                    int iKeyAt = i <= size + (-1) ? sparseArray.keyAt(i) : sparseArray2.keyAt(i - size);
                    Object objA01 = HTZ.A01(htz, iKeyAt);
                    if (objA01 != null && iKeyAt == 40) {
                        Map map = (Map) objA01;
                        C24750yX.A0G(map, 1);
                        BloksStringOverrideFactory bloksStringOverrideFactory = new BloksStringOverrideFactory();
                        bloksStringOverrideFactory.A00 = map;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c03gA0x.element = bloksStringOverrideFactory;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            StringOverrideFactory stringOverrideFactory = (StringOverrideFactory) c03gA0x.element;
            C24750yX.A0F(strA0i2);
            AbstractC165627oS.A1R(peFValueOf2, strA0i2, 3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strValueOf2 = String.valueOf(jA07);
            C24750yX.A0G(strValueOf2, 0);
            qrl.A0D = strValueOf2;
            qrl.A03 = peFValueOf2;
            qrl.A01 = jA07;
            qrl.A0E = strA0i2;
            qrl.A0H = z2;
            qrl.A0G = z3;
            qrl.A0F = z4;
            if (stringOverrideFactory != null) {
                qrl.A08 = stringOverrideFactory;
            }
            if (C24750yX.areEqual(string, "XMDS")) {
                qrl.A02(C0RG.A01);
            }
            if (z) {
                qrl.A05 = null;
            }
            Intent intentA00 = qrl.A00();
            C24750yX.A0F(c118825ig);
            C24750yX.A0G(c118825ig, 1);
            C48061Msv c48061Msv = new C48061Msv();
            c48061Msv.A00 = c118825ig;
            c48061Msv.A01 = c36624HaZ;
            c48061Msv.A02 = interfaceC44543KyPA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C46854MSz c46854MSz = new C46854MSz();
            c46854MSz.A00 = c118825ig;
            c46854MSz.A01 = c36624HaZ;
            c46854MSz.A02 = interfaceC44543KyPA0K;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            fbFragmentActivityA0K.A5G(new LWL(c48061Msv, c46854MSz, 0));
            AbstractC10200Or.A06(fbFragmentActivityA0K, intentA00, 41261);
            return null;
        } catch (Throwable th) {
            smartCaptureLogger.logError("OpenIdCapture call failed", th);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:221:0x02be, code lost:
    
        r5.add(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d4 A[Catch: all -> 0x0364, TRY_ENTER, TryCatch #1 {all -> 0x0364, blocks: (B:144:0x00bb, B:146:0x00c3, B:147:0x00c7, B:150:0x013f, B:152:0x0143, B:154:0x014e, B:160:0x015c, B:159:0x0159, B:153:0x0148, B:161:0x015e, B:163:0x018f, B:165:0x0193, B:167:0x019e, B:173:0x01ac, B:175:0x01b8, B:176:0x01c2, B:178:0x01ca, B:179:0x01d4, B:181:0x01dc, B:182:0x01e6, B:184:0x01ee, B:172:0x01a9, B:166:0x0198, B:185:0x01f8, B:189:0x022d, B:192:0x023a, B:194:0x0240, B:195:0x0245, B:196:0x0252, B:198:0x0258, B:200:0x025e, B:201:0x0262, B:203:0x026d, B:205:0x0279, B:206:0x027b, B:208:0x0281, B:212:0x0292, B:214:0x0298, B:215:0x02a0, B:217:0x02a6, B:219:0x02b2, B:221:0x02be, B:222:0x02c2, B:223:0x02c5, B:224:0x02cb, B:225:0x02cc, B:227:0x02d4, B:230:0x02f7, B:232:0x0301, B:233:0x030b, B:235:0x0325, B:237:0x0337, B:209:0x028b, B:202:0x026b, B:188:0x0228), top: B:245:0x00bb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A1N(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        C118825ig c118825ig = c36624HaZ.A03;
        FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(c118825ig != null ? c118825ig.A00 : null);
        if (fbFragmentActivityA0K == null) {
            return null;
        }
        List list = c44871L9k.A00;
        Object obj = list.get(1);
        String strValueOf = String.valueOf(obj instanceof Number ? AnonymousClass001.A07(obj) : 0L);
        String strA0i = AbstractC44811L6q.A0i(list, 2);
        SmartCaptureLogger smartCaptureLogger = (SmartCaptureLogger) AbstractC272018e.A07(fbFragmentActivityA0K, 132490);
        Parcelable.Creator creator = CommonLoggingFields.CREATOR;
        Pf7 pf7 = Pf7.A02;
        C24750yX.A0F(strA0i);
        smartCaptureLogger.setCommonFields(new CommonLoggingFields(pf7, "v1_selfie", strA0i, strValueOf, null, strValueOf));
        BloksStringOverrideFactory bloksStringOverrideFactory = null;
        ((C32371Zp) AbstractC29061Hl.A06(AbstractC93764aE.A08(fbFragmentActivityA0K), 67005)).A06();
        Integer num = C0RG.A01;
        C24750yX.A0D(QUX.A00);
        FbTrackerProvider fbTrackerProvider = new FbTrackerProvider();
        VersionedCapability versionedCapability = VersionedCapability.Facetracker;
        ARDeliveryFaceTrackerModelsProvider aRDeliveryFaceTrackerModelsProvider = new ARDeliveryFaceTrackerModelsProvider();
        aRDeliveryFaceTrackerModelsProvider.A00 = versionedCapability;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GraphApiFaceTrackerModelsProvider graphApiFaceTrackerModelsProvider = new GraphApiFaceTrackerModelsProvider();
        FallingBackModelsProvider fallingBackModelsProvider = new FallingBackModelsProvider();
        fallingBackModelsProvider.A00 = aRDeliveryFaceTrackerModelsProvider;
        fallingBackModelsProvider.A01 = graphApiFaceTrackerModelsProvider;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DefaultSelfieCaptureExperimentConfigProvider defaultSelfieCaptureExperimentConfigProvider = new DefaultSelfieCaptureExperimentConfigProvider();
        DefaultSmartCaptureLoggerProvider defaultSmartCaptureLoggerProvider = new DefaultSmartCaptureLoggerProvider();
        C24750yX.A0G(num, 0);
        XMDSSelfieCaptureUi xMDSSelfieCaptureUi = new XMDSSelfieCaptureUi();
        XMDSResourcesProvider xMDSResourcesProvider = new XMDSResourcesProvider();
        C24750yX.A0G(N7N.A00, 6);
        smartCaptureLogger.logEvent("bloks_action_called");
        try {
            Object obj2 = list.get(1);
            long jA07 = obj2 instanceof Number ? AnonymousClass001.A07(obj2) : 0L;
            String strA0i2 = AbstractC44811L6q.A0i(list, 2);
            List list2 = (List) list.get(3);
            InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 4);
            InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 5);
            HTZ htz = (HTZ) c44871L9k.A02(6);
            boolean z = htz.getBoolean(35, true);
            boolean z2 = htz.getBoolean(49, false);
            boolean z3 = htz.getBoolean(58, false);
            boolean z4 = htz.getBoolean(59, false);
            boolean z5 = htz.getBoolean(50, false);
            String string = htz.getString(52);
            boolean z6 = htz.getBoolean(36, false);
            boolean z7 = htz.getBoolean(38, false);
            int i = htz.getInt(42, 512);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            SparseArray sparseArray = htz.A06;
            int size = sparseArray.size();
            HXX hxx = htz.A07;
            SparseArray sparseArray2 = (SparseArray) hxx.A00();
            int size2 = sparseArray2.size() + size;
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                int iKeyAt = i2 <= size + (-1) ? sparseArray.keyAt(i2) : sparseArray2.keyAt(i2 - size);
                Object objA01 = HTZ.A01(htz, iKeyAt);
                if (objA01 != null && iKeyAt == 51) {
                    c03gA0x.element = objA01;
                    break;
                }
                i2++;
            }
            Map map = (Map) c03gA0x.element;
            boolean z8 = htz.getBoolean(62, false);
            C0BN c0bn = new C0BN();
            C0BN c0bn2 = new C0BN();
            C0BN c0bn3 = new C0BN();
            C0BN c0bn4 = new C0BN();
            int size3 = sparseArray.size();
            SparseArray sparseArray3 = (SparseArray) hxx.A00();
            int size4 = sparseArray3.size() + size3;
            int i3 = 0;
            while (true) {
                if (i3 >= size4) {
                    break;
                }
                int iKeyAt2 = i3 <= size3 + (-1) ? sparseArray.keyAt(i3) : sparseArray3.keyAt(i3 - size3);
                Object objA012 = HTZ.A01(htz, iKeyAt2);
                if (objA012 == null || iKeyAt2 != 63) {
                    i3++;
                } else {
                    Map map2 = (Map) objA012;
                    if (map2.containsKey("should_enable_experimental_model_downloader")) {
                        c0bn.element = C24750yX.areEqual(map2.get("should_enable_experimental_model_downloader"), ConstantsKt.CAMERA_ID_BACK);
                    }
                    if (map2.containsKey("should_enable_prefetch_downloader")) {
                        c0bn2.element = C24750yX.areEqual(map2.get("should_enable_prefetch_downloader"), ConstantsKt.CAMERA_ID_BACK);
                    }
                    if (map2.containsKey("should_enable_experimental_overlay")) {
                        c0bn3.element = C24750yX.areEqual(map2.get("should_enable_experimental_overlay"), ConstantsKt.CAMERA_ID_BACK);
                    }
                    if (map2.containsKey("prefer_logged_out_downloader")) {
                        c0bn4.element = C24750yX.areEqual(map2.get("prefer_logged_out_downloader"), ConstantsKt.CAMERA_ID_BACK);
                    }
                }
            }
            C24750yX.A0F(strA0i2);
            C24750yX.A0F(list2);
            boolean z9 = c0bn.element;
            boolean z10 = c0bn2.element;
            boolean z11 = c0bn3.element;
            boolean z12 = c0bn4.element;
            C18O.A1L(strA0i2, 2, list2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strValueOf2 = String.valueOf(jA07);
            String strA2S = A2S(".jpg");
            String strA2S2 = A2S(".mp4");
            if (strA2S == null || strA2S2 == null) {
                smartCaptureLogger.logError("Failed to create temp file", null);
            }
            DefaultEvidenceRecorderProvider defaultEvidenceRecorderProvider = new DefaultEvidenceRecorderProvider();
            defaultEvidenceRecorderProvider.A05 = strA2S2;
            defaultEvidenceRecorderProvider.A04 = strA2S;
            if (z6) {
                defaultEvidenceRecorderProvider.A04 = strA2S;
            } else if (z7) {
                String strA2S3 = A2S(".jpg");
                if (strA2S3 == null) {
                    smartCaptureLogger.logError("Failed to create temp file", null);
                }
                List listA07 = C24750yX.A07(strA2S3);
                ArrayList arrayList = defaultEvidenceRecorderProvider.A06;
                arrayList.clear();
                for (Object obj3 : listA07) {
                    if (obj3 != null) {
                        arrayList.add(obj3);
                    }
                }
                defaultEvidenceRecorderProvider.A00 = i;
                defaultEvidenceRecorderProvider.A04 = null;
            }
            Boolean boolValueOf = Boolean.valueOf(z5);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            Integer num2 = C0RG.A0C;
            EnumC52172Pec enumC52172Pec = z8 ? EnumC52172Pec.A04 : EnumC52172Pec.A02;
            Boolean boolValueOf3 = Boolean.valueOf(z3);
            if (map != null) {
                bloksStringOverrideFactory = new BloksStringOverrideFactory();
                bloksStringOverrideFactory.A00 = map;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            ChallengeProvider challengeProvider = null;
            if (!list2.isEmpty()) {
                try {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        EnumC39886IwV[] enumC39886IwVArrValues = EnumC39886IwV.values();
                        int length = enumC39886IwVArrValues.length;
                        for (int i4 = 0; i4 < length; i4++) {
                            EnumC39886IwV enumC39886IwV = enumC39886IwVArrValues[i4];
                            if (AbstractC18140lj.A0c(enumC39886IwV.text, strA0h, true)) {
                                break;
                            }
                        }
                        throw AnonymousClass001.A0L("Incorrect value argument");
                    }
                    challengeProvider = new ChallengeProvider(arrayListA0t);
                } catch (IllegalArgumentException unused) {
                }
                if (challengeProvider == null) {
                    smartCaptureLogger.logError("Couldn't parse raw head movements", null);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    arrayListA0t2.add(EnumC39886IwV.A03);
                    arrayListA0t2.add(EnumC39886IwV.A04);
                    arrayListA0t2.add(EnumC39886IwV.A05);
                    challengeProvider = new ChallengeProvider(arrayListA0t2);
                }
            }
            if (z) {
                defaultSelfieCaptureExperimentConfigProvider = null;
            }
            if (C24750yX.areEqual(string, "XMDS")) {
                xMDSSelfieCaptureUi = new XMDSSelfieCaptureUi();
                xMDSResourcesProvider = new XMDSResourcesProvider();
            }
            C24750yX.A0F(c118825ig);
            C24750yX.A0G(c118825ig, 1);
            MT1 mt1 = new MT1();
            mt1.A00 = c118825ig;
            mt1.A01 = c36624HaZ;
            mt1.A02 = interfaceC44543KyPA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MT0 mt0 = new MT0();
            mt0.A00 = c118825ig;
            mt0.A01 = c36624HaZ;
            mt0.A02 = interfaceC44543KyPA0K;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            fbFragmentActivityA0K.A5G(new LWL(mt1, mt0, 1));
            AbstractC10200Or.A06(fbFragmentActivityA0K, QUX.A00(fbFragmentActivityA0K, defaultEvidenceRecorderProvider, challengeProvider, enumC52172Pec, defaultSelfieCaptureExperimentConfigProvider, fallingBackModelsProvider, fbTrackerProvider, defaultSmartCaptureLoggerProvider, xMDSResourcesProvider, bloksStringOverrideFactory, xMDSSelfieCaptureUi, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf2, num, num2, strValueOf2, strA0i2, jA07, z4, z9, z11, z10, z12), 42592);
            return null;
        } catch (Throwable th) {
            smartCaptureLogger.logError("OpenSelfieCapture call failed", th);
            throw th;
        }
    }

    public static final Object A1O(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        int iIntValue;
        String strA2N = A2N(c44871L9k);
        JSJ jsj = (JSJ) AbstractC36699Hbm.A00(c36624HaZ).A07.get(strA2N);
        if (jsj == null) {
            throw AbstractC10760Rg.A04(AbstractC10760Rg.A0k("Value for referenced id ", strA2N, " not found! "), "\n\nYou are running parseEmbedded without the parent Bloks Context needed to process the data manifests. If you are implementing a new feature, check to makesure you're not calling evaluateWithoutTreeDANGEROUSLY on your signature. Otherwise, this is an infra error that you should post in the Bloks Q&A group about.");
        }
        Integer num = jsj.A01;
        if (num != null && (iIntValue = num.intValue()) != 0) {
            strA2N = LDS.A01(C0RG.A00, strA2N, c36624HaZ.A0D, iIntValue);
        }
        Map map = c36624HaZ.A0F;
        if (map == null) {
            HY9 hy9A00 = jsj.A00.A00(null, null);
            hy9A00.A02();
            return AbstractC36680HbT.A01(c36624HaZ, C44871L9k.A01, hy9A00, C0RG.A00);
        }
        MZL mzl = (MZL) map.get(strA2N);
        if (mzl == null) {
            C36644Hat c36644Hat = new C36644Hat(AnonymousClass001.A0x());
            C118825ig c118825ig = c36624HaZ.A03;
            InterfaceC44543KyP interfaceC44543KyP = c36624HaZ.A09;
            List list = c36624HaZ.A0D;
            Map map2 = c36624HaZ.A0E;
            HYN hyn = c36624HaZ.A04;
            InterfaceC44380Kvi interfaceC44380Kvi = c36624HaZ.A08;
            String str = c36624HaZ.A0B;
            InterfaceC44570Kyq interfaceC44570Kyq = c36624HaZ.A02;
            String str2 = c36624HaZ.A01;
            if (str2 == null) {
                throw C18N.A0j();
            }
            C36624HaZ c36624HaZ2 = new C36624HaZ(interfaceC44570Kyq, c118825ig, (C118825ig) c36624HaZ.A0C.get(), hyn, c36624HaZ.A05, c36644Hat, c36624HaZ.A07, interfaceC44380Kvi, interfaceC44543KyP, c36624HaZ.A0A, str, str2, list, map2, map, c36624HaZ.A0G);
            HY9 hy9A002 = jsj.A00.A00(null, null);
            hy9A002.A02();
            Object objA01 = AbstractC36680HbT.A01(c36624HaZ2, C44871L9k.A01, hy9A002, C0RG.A00);
            Set set = c36644Hat.A00;
            C24750yX.A0G(set, 2);
            mzl = new MZL();
            mzl.A00 = objA01;
            mzl.A01 = set;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(strA2N, mzl);
        }
        InterfaceC44483KxP interfaceC44483KxP = c36624HaZ.A06;
        if (interfaceC44483KxP != null) {
            interfaceC44483KxP.A5H(mzl.A01);
        }
        return mzl.A00;
    }

    public static final Object A1P(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Object objA00 = c44871L9k.A00();
        C24750yX.A0C(objA00);
        String strA00 = AbstractC36964HgE.A00(objA00);
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw AnonymousClass001.A0O();
        }
        HYP hypA04 = HYL.A04(c118825ig);
        if (!C2IO.A03()) {
            throw AnonymousClass001.A0T("Accessing state is only supported from the UI Thread");
        }
        AbstractC40851qU.A01("Bloks Reduce");
        if (hypA04.A0O) {
            AbstractC36971HgL.A02("BloksTreeManager", "Trying to access a tree on a destroyed BloksTreeManager");
        }
        C2IO.A02(AbstractC36434HSp.A00(16));
        HTZ htzA01 = HYP.A01(hypA04, hypA04.A0I);
        C39355Inc c39355Inc = new C39355Inc();
        c39355Inc.A02 = strA00;
        c39355Inc.A00 = c36624HaZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (htzA01 != AbstractC36696Hbj.A00(null, c39355Inc, htzA01)) {
            throw AnonymousClass001.A0P("Reflow traversal produced an updated component");
        }
        AbstractC40851qU.A00();
        return null;
    }

    public static final Object A1Q(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Runnable o9x;
        C36624HaZ c36624HaZ2 = c36624HaZ;
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type android.os.Handler");
        Handler handler = (Handler) objA02;
        InterfaceC44543KyP interfaceC44543KyPA0J = A0J(c44871L9k);
        if (C2IO.A03() || !C24750yX.areEqual(handler.getLooper(), Looper.getMainLooper())) {
            if (C2IO.A03() && !C24750yX.areEqual(handler.getLooper(), Looper.getMainLooper())) {
                C118825ig c118825ig = c36624HaZ2.A03;
                if (c118825ig == null) {
                    c36624HaZ2 = null;
                } else {
                    HYP hypA04 = HYL.A04(c118825ig);
                    C24750yX.A0C(hypA04);
                    HYN hynA06 = hypA04.A06();
                    Map mapA07 = hypA04.A07();
                    List list = c36624HaZ2.A0D;
                    LBM lbmA03 = HYL.A03(c118825ig);
                    String str = (String) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0247);
                    Integer num = C0RG.A01;
                    C44871L9k c44871L9k2 = c36624HaZ2.A07;
                    C24750yX.A0F(hynA06);
                    C24750yX.A0F(mapA07);
                    C24750yX.A0G(mapA07, 2);
                    C49945O5e c49945O5e = new C49945O5e();
                    c49945O5e.A00 = hynA06;
                    c49945O5e.A01 = mapA07;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c36624HaZ2 = new C36624HaZ(null, null, c118825ig, hynA06, c49945O5e, null, c44871L9k2, lbmA03, interfaceC44543KyPA0J, num, str, null, list, mapA07, null, false);
                }
            }
            o9x = new O9x(c36624HaZ2, interfaceC44543KyPA0J);
        } else {
            o9x = new O9w(c36624HaZ2, interfaceC44543KyPA0J);
        }
        handler.post(o9x);
        return null;
    }

    public static final Object A1R(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        HTZ htz = (HTZ) AbstractC44810L6p.A0e(c44871L9k, 0);
        if (htz == null) {
            return null;
        }
        JU5 ju5 = new JU5(htz.A0I(), htz.A0E(), htz.A0H(), htz.getString(42), htz.getString(43), htz.getLong(40, 0L), htz.getLong(36, 0L));
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw AnonymousClass001.A0O();
        }
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        L72 l72 = new L72(context, 25);
        C41629Jkk c41629Jkk = (C41629Jkk) AbstractC272018e.A07(context, 115356);
        FbUserSession fbUserSession = (FbUserSession) c118825ig.A00(R.id._name_removed__res_0x7f0b026b);
        L72 l722 = new L72(context, 23);
        L72 l723 = new L72(context, 24);
        C24750yX.A0G(fbUserSession, 0);
        C40220J5j c40220J5j = (C40220J5j) C273418w.A0D(c41629Jkk.A03);
        JX4 jx4 = new JX4(fbUserSession, ju5, c41629Jkk, l722, l723, l72, l72);
        L77 l77 = (L77) C273418w.A0D(c40220J5j.A05);
        String strA00 = AnonymousClass000.A00(39);
        if (l77.A08(strA00) && ((L77) C273418w.A0D(c40220J5j.A05)).A08(AnonymousClass000.A00(18))) {
            jx4.A00();
            return null;
        }
        if (C273418w.A0D(c40220J5j.A03) == C02P.A0Q) {
            ((C51p) C273418w.A0D(c40220J5j.A04)).A00((Context) C273418w.A0D(c40220J5j.A02)).AHf(new C39007Ief(jx4, 0), new String[]{strA00, AnonymousClass000.A00(18)});
            return null;
        }
        C273418w.A0G(c40220J5j.A01);
        Context context2 = (Context) C273418w.A0D(c40220J5j.A02);
        C46388LzG c46388LzG = new C46388LzG(jx4);
        Map mapA0x = C18O.A0x("first_permission_request", (((L77) C273418w.A0D(c40220J5j.A05)).A07(AnonymousClass000.A00(18)) || ((L77) C273418w.A0D(c40220J5j.A05)).A07(strA00)) ? ConstantsKt.CAMERA_ID_BACK : "");
        MRB mrb = new MRB();
        mrb.A00 = "ANDROID_CALENDAR_EVENT";
        mrb.A01 = mapA0x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        N6J.A00(context2, c46388LzG, mrb, "CALENDAR_ACCESS", null).A03(fbUserSession);
        return null;
    }

    public static final Object A1S(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.Number");
        long jA07 = AnonymousClass001.A07(objA01);
        boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(2));
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 3);
        Object objA02 = c44871L9k.A02(4);
        AbstractC44810L6p.A1J(objA02);
        String str = (String) objA02;
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(str, 1);
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c118825ig);
        InterfaceC44543KyP interfaceC44543KyP = c36624HaZ.A09;
        List list = c36624HaZ.A0D;
        Map map = c36624HaZ.A0E;
        HYN hyn = c36624HaZ.A04;
        InterfaceC44483KxP interfaceC44483KxP = c36624HaZ.A06;
        Map map2 = c36624HaZ.A0F;
        InterfaceC44380Kvi interfaceC44380Kvi = c36624HaZ.A08;
        String str2 = c36624HaZ.A0B;
        InterfaceC44570Kyq interfaceC44570Kyq = c36624HaZ.A02;
        String str3 = c36624HaZ.A01;
        if (str3 == null) {
            throw C18N.A0j();
        }
        Integer num = c36624HaZ.A0A;
        C48083MtK c48083MtK = new C48083MtK(new C36624HaZ(interfaceC44570Kyq, c118825ig, (C118825ig) c36624HaZ.A0C.get(), hyn, c36624HaZ.A05, interfaceC44483KxP, c36624HaZ.A07, interfaceC44380Kvi, interfaceC44543KyP, num, str2, str3, list, map, map2, true), interfaceC44543KyPA00, str, weakReferenceA1C);
        MY5 my5 = new MY5();
        Handler handlerA09 = AnonymousClass001.A09();
        my5.A01 = handlerA09;
        my5.A00 = jA07;
        my5.A05 = zA01;
        my5.A04 = false;
        my5.A06 = true;
        my5.A02 = c48083MtK;
        O9M o9m = new O9M(my5);
        my5.A03 = o9m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        my5.A06 = false;
        handlerA09.postDelayed(o9m, jA07);
        AbstractMap abstractMap = (AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0251);
        MY5 my52 = (MY5) abstractMap.get(str);
        if (my52 != null) {
            my52.A00();
            AbstractC36971HgL.A02("BloksTimer", AbstractC10760Rg.A0k("Timer with id ", str, " already exists. Overwriting previous timer."));
        }
        abstractMap.put(str, my5);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005e A[PHI: r2
      0x005e: PHI (r2v3 X.5ig) = (r2v2 X.5ig), (r2v9 X.5ig) binds: [B:30:0x0051, B:32:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A1T(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Context context;
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA02;
        String strA2O = A2O(c44871L9k, 1);
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 2);
        HTZ htz = (HTZ) AbstractC44810L6p.A0e(c44871L9k, 3);
        String strA11 = AbstractC22357AkI.A11(htz, "", 35);
        String strA112 = AbstractC22357AkI.A11(htz, "", 41);
        String strA113 = AbstractC22357AkI.A11(htz, "", 45);
        String strA114 = AbstractC22357AkI.A11(htz, "", 42);
        String strA115 = AbstractC22357AkI.A11(htz, "", 44);
        String strA116 = AbstractC22357AkI.A11(htz, "", 46);
        String strA117 = AbstractC22357AkI.A11(htz, "", 43);
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            c118825ig = (C118825ig) c36624HaZ.A0C.get();
            context = c118825ig != null ? c118825ig.A00 : null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
        if (fragmentActivity == null) {
            C18960nH.A0E("BKBloksFxActionLaunch3POAuthImpl", "Can't get host activity");
            return null;
        }
        if (!strA113.equals("spotify")) {
            NEU.A00.A00(fragmentActivity, new O60(c36624HaZ, interfaceC44543KyPA00, strA2O), strA112, str, strA11);
            return null;
        }
        List listA0w = C18O.A0w(strA117, " ", 0);
        C24750yX.A0G(listA0w, 3);
        Integer num = C0RG.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (strA115.length() == 0) {
            throw AnonymousClass001.A0L("Redirect URI can't be null or empty");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AuthorizationRequest authorizationRequest = new AuthorizationRequest(null, num, strA114, strA115, strA116, null, mapA0w, C18N.A1b(listA0w, 0));
        Uri uri = C8E0.A00;
        PackageManager packageManager = fragmentActivity.getPackageManager();
        if (packageManager == null || !C0Nt.A05(packageManager, "com.spotify.music", false)) {
            fragmentActivity.startActivity(new Intent("android.intent.action.VIEW", authorizationRequest.A00()));
            return null;
        }
        C48361N0b.A00(fragmentActivity, authorizationRequest);
        return null;
    }

    public static final Object A1U(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        AbstractC44953LDy.A01(c36624HaZ);
        List list = c44871L9k.A00;
        List<Map> list2 = (List) A2K(list, 0);
        String str = (String) A2K(list, 1);
        JYB jyb = (JYB) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 114966);
        jyb.A01 = str;
        for (Map map : list2) {
            String strA0t = AbstractC93744aC.A0t("mi", map);
            Object obj = map.get(MDp.__redex_internal_original_name);
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zA1U = AnonymousClass001.A1U(obj);
            String strA0t2 = AbstractC93744aC.A0t("bi", map);
            Object obj2 = map.get(MDo.__redex_internal_original_name);
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iA01 = AnonymousClass001.A01(obj2);
            String strA0t3 = AbstractC93744aC.A0t("r", map);
            String strA0t4 = AbstractC93744aC.A0t("ti", map);
            Object obj3 = map.get("sp");
            C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Int");
            Long lA0l = C18N.A0l(AnonymousClass001.A01(obj3));
            String strA0t5 = AbstractC93744aC.A0t("si", map);
            J6Q j6q = new J6Q();
            j6q.A08 = strA0t;
            j6q.A09 = zA1U;
            j6q.A06 = strA0t2;
            j6q.A02 = -1L;
            j6q.A01 = iA01;
            j6q.A04 = strA0t3;
            j6q.A07 = strA0t4;
            j6q.A03 = lA0l;
            j6q.A05 = strA0t5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object obj4 = map.get("i");
            C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.Long");
            j6q.A02 = AnonymousClass001.A07(obj4);
            Object obj5 = map.get("d");
            C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.Long");
            j6q.A00 = AnonymousClass001.A07(obj5);
            jyb.A01(j6q, false);
        }
        return null;
    }

    public static final Object A1V(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
        List list = c44871L9k.A00;
        if (list.size() != 0) {
            C118825ig c118825ig = (C118825ig) list.get(0);
            Object obj = list.get(1);
            if (obj != null) {
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) obj).A00;
                C24750yX.A0C(interfaceC44543KyP);
                C24750yX.A0F(c118825ig);
                C24750yX.A0G(c118825ig, 3);
                C48029MsN c48029MsN = new C48029MsN();
                c48029MsN.A02 = interfaceC44543KyP;
                c48029MsN.A01 = c36624HaZ;
                c48029MsN.A00 = c118825ig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C272118f.A01(132470);
                Context context = abstractC36523HXaA01.A00;
                C49810Nzn c49810Nzn = new C49810Nzn();
                c49810Nzn.A00 = c48029MsN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LZG lzg = new LZG(c49810Nzn, "com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
                lzg.A00 = c48029MsN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int iA00 = AbstractC93744aC.A00(context);
                if (iA00 != 0 && iA00 != 2) {
                    C48029MsN.A00(c48029MsN, c48029MsN.A00, "error", null);
                    return null;
                }
                AnonymousClass416 anonymousClass416A04 = new M8A(context, InterfaceC33531cC.A00, M8A.A00, C33561cF.A02).A04();
                C24750yX.A0C(anonymousClass416A04);
                anonymousClass416A04.A03(new C49906O3o(new C29971E3m(14, context, lzg), 2), C41O.A00);
                anonymousClass416A04.A0A(new C49900O3c(c48029MsN, 0));
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0213 A[Catch: IOException -> 0x045e, TryCatch #3 {IOException -> 0x045e, blocks: (B:158:0x014b, B:160:0x0184, B:162:0x0191, B:165:0x01bb, B:168:0x01c5, B:170:0x01cf, B:171:0x01d1, B:173:0x01df, B:174:0x01e1, B:176:0x01e8, B:177:0x01f1, B:178:0x01f2, B:189:0x020b, B:191:0x0213, B:194:0x022c, B:196:0x0241, B:197:0x0246, B:199:0x024a, B:204:0x0259, B:206:0x025f, B:208:0x0275, B:210:0x0281, B:211:0x028c, B:213:0x02b2, B:218:0x02c3, B:220:0x02c7, B:221:0x02d9, B:225:0x02f2, B:227:0x02fe, B:228:0x0306, B:230:0x0374, B:231:0x0383, B:233:0x0393, B:234:0x039e, B:236:0x03b6, B:237:0x03bd, B:238:0x03be, B:243:0x03e0, B:244:0x03f0, B:246:0x03f6, B:248:0x03fc, B:249:0x040a, B:251:0x040f, B:252:0x0426, B:254:0x0439, B:256:0x0454, B:216:0x02bb, B:217:0x02c2, B:188:0x0207), top: B:273:0x014b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0275 A[Catch: IOException -> 0x045e, TryCatch #3 {IOException -> 0x045e, blocks: (B:158:0x014b, B:160:0x0184, B:162:0x0191, B:165:0x01bb, B:168:0x01c5, B:170:0x01cf, B:171:0x01d1, B:173:0x01df, B:174:0x01e1, B:176:0x01e8, B:177:0x01f1, B:178:0x01f2, B:189:0x020b, B:191:0x0213, B:194:0x022c, B:196:0x0241, B:197:0x0246, B:199:0x024a, B:204:0x0259, B:206:0x025f, B:208:0x0275, B:210:0x0281, B:211:0x028c, B:213:0x02b2, B:218:0x02c3, B:220:0x02c7, B:221:0x02d9, B:225:0x02f2, B:227:0x02fe, B:228:0x0306, B:230:0x0374, B:231:0x0383, B:233:0x0393, B:234:0x039e, B:236:0x03b6, B:237:0x03bd, B:238:0x03be, B:243:0x03e0, B:244:0x03f0, B:246:0x03f6, B:248:0x03fc, B:249:0x040a, B:251:0x040f, B:252:0x0426, B:254:0x0439, B:256:0x0454, B:216:0x02bb, B:217:0x02c2, B:188:0x0207), top: B:273:0x014b, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A1W(C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws AbstractC79203mA {
        boolean z;
        MJG mjg;
        String str;
        Activity activityA00;
        AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
        Context context = abstractC36523HXaA01.A00;
        C48696NKy c48696NKy = new C48696NKy();
        c48696NKy.A00 = context;
        c48696NKy.A0I = C273518x.A00(16449);
        c48696NKy.A0D = AbstractC22354AkF.A0A();
        c48696NKy.A0E = C273518x.A00(98421);
        c48696NKy.A08 = C18N.A0L();
        c48696NKy.A07 = C273518x.A00(67732);
        c48696NKy.A0A = C273518x.A00(131478);
        c48696NKy.A06 = C27791Ba.A00(context, 65621);
        c48696NKy.A05 = C273318u.A01(context, 131473);
        c48696NKy.A0G = ECG.A0M();
        c48696NKy.A09 = C273318u.A00(131611);
        c48696NKy.A04 = C273318u.A00(115611);
        c48696NKy.A0F = C273318u.A01(context, 131578);
        Set setA0A = AbstractC272018e.A0A(381);
        C24750yX.A0C(setA0A);
        c48696NKy.A0J = setA0A;
        c48696NKy.A0H = C273518x.A00(16407);
        c48696NKy.A02 = C273318u.A00(132363);
        c48696NKy.A0B = C273318u.A00(67863);
        C273418w c273418wA00 = C273518x.A00(132367);
        c48696NKy.A0C = c273418wA00;
        c48696NKy.A03 = C273318u.A00(101383);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((NMC) C273418w.A0D(c273418wA00)).A02("caa_login");
        ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A00("session_initialization_start");
        List list = c44871L9k.A00;
        HTZ htz = (HTZ) AbstractC93744aC.A0g(list, 0);
        String strA11 = AbstractC22357AkI.A11(htz, "", 35);
        AbstractC38141kx abstractC38141kxA0F = ((C47P) C273418w.A0D(c48696NKy.A0E)).A0F(strA11);
        C24750yX.A0C(abstractC38141kxA0F);
        ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A00("read_response_tree_done");
        if (AbstractC93744aC.A1T(abstractC38141kxA0F, "is_account_switcher_login", false)) {
            z = true;
            if (!((C4MQ) C273418w.A0D(c48696NKy.A0G)).Ac4(18308852877840494L)) {
                z = false;
                N1A n1a = (N1A) C273418w.A0D(c48696NKy.A05);
                Iterator itA0x = AbstractC44810L6p.A0x(new LPW(n1a, AbstractC44811L6q.A0Q(n1a.A03)), AnonymousClass001.A0t());
                while (itA0x.hasNext()) {
                    try {
                        AbstractC44810L6p.A0g(itA0x).run();
                    } catch (Exception e) {
                        AbstractC19000nL.A04("MSGBloksCaaHandleLoginResponseImplementation", "Exception in onBeforeAuthListeners operation", e);
                    }
                }
            }
        }
        try {
            C48390N2d c48390N2d = (C48390N2d) C273418w.A0D(c48696NKy.A0A);
            C44955LEa c44955LEa = (C44955LEa) C273418w.A0D(((C85863zD) C273418w.A0D(c48696NKy.A04)).A01);
            mjg = MJG.A0J;
            String strA00 = mjg.A00(c44955LEa.A03(mjg, false));
            C24750yX.A0C(strA00);
            C273418w.A0C(c48390N2d.A00).markerAnnotate(2293785, "login_tti_perf_exp_group", strA00);
        } catch (IOException e2) {
            C18960nH.A0Q("MSGBloksCaaHandleLoginResponseImplementation", e2, "M4A session initialization error");
            N1A n1a2 = (N1A) C273418w.A0D(c48696NKy.A05);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(new LPZ(n1a2, AbstractC44811L6q.A0Q(n1a2.A03), e2));
            arrayListA0t.add(new C45108LPa(n1a2, AbstractC44811L6q.A0Q(n1a2.A0h), e2));
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                try {
                    AbstractC44810L6p.A0g(it).run();
                } catch (Exception e3) {
                    ((NFx) C273418w.A0D(c48696NKy.A03)).A01(null, e3, C0RG.A1G);
                    AbstractC19000nL.A04("MSGBloksCaaHandleLoginResponseImplementation", "Exception in onAuthFailedListeners operation", e3);
                }
            }
        }
        if (AbstractC18130li.A0Q(strA11)) {
            ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A02((short) 3);
            return null;
        }
        InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 1);
        boolean zA1P = C18P.A1P(101239);
        c48696NKy.A01 = (AnonymousClass497) C272118f.A01(65648);
        N06 n06 = (N06) AbstractC272018e.A05(131617);
        String string = htz.getString(36);
        String str2 = string != null ? string : "";
        String string2 = htz.getString(38);
        String str3 = string2 != null ? string2 : "";
        EnumC46605MHn enumC46605MHn = (EnumC46605MHn) EnumC46605MHn.A00.get(str2);
        if (enumC46605MHn == null) {
            enumC46605MHn = EnumC46605MHn.A0B;
        }
        c48696NKy.A0L = enumC46605MHn;
        EnumC46604MHm enumC46604MHm = (EnumC46604MHm) EnumC46604MHm.A00.get(str3);
        if (enumC46604MHm == null) {
            enumC46604MHm = EnumC46604MHm.A0A;
        }
        c48696NKy.A0K = enumC46604MHm;
        EnumC46605MHn enumC46605MHn2 = c48696NKy.A0L;
        String strA0q = null;
        if (enumC46605MHn2 == null) {
            C24750yX.A0O("loginType");
            throw C0RU.createAndThrow();
        }
        int iOrdinal = enumC46605MHn2.ordinal();
        if (iOrdinal == 0 || iOrdinal == 5) {
            str = "identifier";
        } else {
            if (iOrdinal != 1 && iOrdinal != 2) {
                AuthenticationResultImpl authenticationResultImplA00 = n06.A00(abstractC38141kxA0F, strA0q, "MSGBloksCaaHandleLoginResponseImplementation", zA1P);
                if (!z) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("login_type", str2);
                    mapA0w.put("login_source", str3);
                    mapA0w.put("is_account_switcher_login", AbstractC93744aC.A1T(abstractC38141kxA0F, "is_account_switcher_login", false) ? "true" : "false");
                    NPK npkA0b = AbstractC44812L6r.A0b(c48696NKy.A02);
                    EnumC46611MHt enumC46611MHt = EnumC46611MHt.A3j;
                    C62112rg c62112rgA00 = NPK.A00(npkA0b);
                    if (c62112rgA00.isSampled()) {
                        AbstractC44813L6s.A0z(c62112rgA00, enumC46611MHt.name, mapA0w);
                    }
                    if ((!(abstractC36523HXaA01 instanceof LD7) || ((LD7) abstractC36523HXaA01).A01.isVisible()) && (activityA00 = LBN.A00(context)) != null) {
                        Intent intentPutExtra = C18N.A0E(context, SwitchAccountsSilentActivity.class).putExtra("extra_auth_complete_auth_result", authenticationResultImplA00);
                        C24750yX.A0C(intentPutExtra);
                        AbstractC10200Or.A09(activityA00, intentPutExtra);
                        activityA00.finish();
                        return null;
                    }
                    return null;
                }
                FacebookCredentials facebookCredentials = authenticationResultImplA00.A00;
                String str4 = authenticationResultImplA00.A05;
                boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA0F, "auto_login_sso", false);
                if (zA1T) {
                    C18N.A1I(C273418w.A0A(c48696NKy.A08), AbstractC47637Mlg.A0D, true);
                }
                boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kxA0F, "is_lisa_sso_login", false);
                ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A00("read_response_fields_done");
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                C24750yX.A0F(facebookCredentials);
                C24750yX.A0F(str4);
                AnonymousClass497 anonymousClass497 = c48696NKy.A01;
                String str5 = "loggedInUserSessionManager";
                if (anonymousClass497 != null) {
                    anonymousClass497.Ctf(facebookCredentials, true);
                    EnumC46604MHm enumC46604MHm2 = c48696NKy.A0K;
                    if (enumC46604MHm2 != null) {
                        if (enumC46604MHm2 == EnumC46604MHm.A09) {
                            C48c c48cA0A = C273418w.A0A(c48696NKy.A08);
                            C28051Cd c28051CdA0S = C18N.A0S(C1YB.A02, str4);
                            C24750yX.A0C(c28051CdA0S);
                            C18N.A1I(c48cA0A, c28051CdA0S, true);
                        }
                        int iA03 = ((C44955LEa) C273418w.A0D(((C85863zD) C273418w.A0D(c48696NKy.A04)).A01)).A03(mjg, true);
                        if (iA03 != 1 && iA03 != 3) {
                            C1CP c1cp = new C1CP();
                            c1cp.A04(str4);
                            AnonymousClass497 anonymousClass4972 = c48696NKy.A01;
                            if (anonymousClass4972 != null) {
                                anonymousClass4972.Ctk(new User(c1cp));
                            }
                        }
                        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0F, "credential_type", null);
                        FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC272018e.A07(context, 65552));
                        Object objA0D = C273418w.A0D(c48696NKy.A0B);
                        C24750yX.A0G(fbUserSessionA0A, 1);
                        AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A0N), new C29026Dlo(objA0D, fbUserSessionA0A, context, strA0q2, null, 7), AbstractC93754aD.A10(), 2);
                        ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A00("save_credentials_done");
                        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c48696NKy.A08);
                        C24750yX.A0G(fbSharedPreferencesA0B, 0);
                        C24750yX.A0G(str4, 1);
                        C48c c48cEdit = fbSharedPreferencesA0B.edit();
                        c48cEdit.Co4(C18O.A0K(AbstractC37941kT.A02, str4));
                        c48cEdit.commitImmediately();
                        ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A00("remove_user_id_from_blocklist_done");
                        String str6 = authenticationResultImplA00.A04;
                        if (str6 != null) {
                            ((C59362mL) C273418w.A0D(c48696NKy.A07)).A03(str6, "MSGBloksCaaLoginResponseImplementation", str2, str3);
                        }
                        C48c c48cA0A2 = C273418w.A0A(c48696NKy.A08);
                        c48cA0A2.Co4(C1YC.A0b);
                        c48cA0A2.commit();
                        if (zA1T) {
                            C18N.A1I(C273418w.A0A(c48696NKy.A08), AbstractC37941kT.A0M, true);
                        }
                        C18N.A1I(C18P.A0V(((NCA) C272118f.A01(98710)).A00), C1YC.A0e, false);
                        AnonymousClass497 anonymousClass4973 = c48696NKy.A01;
                        if (anonymousClass4973 == null) {
                            C24750yX.A0O("loggedInUserSessionManager");
                            throw C0RU.createAndThrow();
                        }
                        anonymousClass4973.D13();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        boolean z2 = true;
                        int iA032 = ((C44955LEa) C273418w.A0D(((C85863zD) C273418w.A0D(c48696NKy.A04)).A01)).A03(mjg, true);
                        if (iA032 != 2 && iA032 != 3) {
                            z2 = false;
                        }
                        Iterator it2 = ((N1A) C273418w.A0D(c48696NKy.A05)).A01(authenticationResultImplA00, null).iterator();
                        while (it2.hasNext()) {
                            Runnable runnableA0g = AbstractC44810L6p.A0g(it2);
                            if (z2) {
                                try {
                                    arrayListA0t2.add(ECH.A0p(c48696NKy.A0H).submit(runnableA0g));
                                } catch (Exception e4) {
                                    ((NFx) C273418w.A0D(c48696NKy.A03)).A01(null, e4, C0RG.A02);
                                    AbstractC19000nL.A04("MSGBloksCaaHandleLoginResponseImplementation", "Exception in onAuthCompleteListeners operation", e4);
                                }
                            } else {
                                runnableA0g.run();
                            }
                        }
                        ((C49Y) C273418w.A0D(c48696NKy.A06)).Cus("com.facebook.orca.accountlogin.ACTION_MESSENGER_LOGIN");
                        if (arrayListA0t2.isEmpty()) {
                            C48696NKy.A00(context, fbUserSessionA0M, abstractC36523HXaA01, c48696NKy, c36624HaZ, interfaceC44543KyPA0K, zA1T, zA1T2);
                            return null;
                        }
                        C1E6.A04(arrayListA0t2).A00(new OG0(context, fbUserSessionA0M, abstractC36523HXaA01, c48696NKy, c36624HaZ, interfaceC44543KyPA0K, zA1T, zA1T2), C273418w.A0E(c48696NKy.A0H));
                        return null;
                    }
                    str5 = "loginSource";
                }
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            }
            str = "uid";
        }
        strA0q = AbstractC93744aC.A0q(abstractC38141kxA0F, str, null);
        AuthenticationResultImpl authenticationResultImplA002 = n06.A00(abstractC38141kxA0F, strA0q, "MSGBloksCaaHandleLoginResponseImplementation", zA1P);
        if (!z) {
        }
    }

    public static final Object A1X(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        ListenableFuture c1fj;
        AbstractC44953LDy.A01(c36624HaZ);
        if (c44871L9k.A00.size() == 0) {
            return null;
        }
        Object objA00 = c44871L9k.A00();
        C24750yX.A0K(objA00, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
        C24750yX.A0C(((C118825ig) objA00).A00);
        C48622NCu c48622NCu = new C48622NCu(c36624HaZ, A0J(c44871L9k));
        try {
            c1fj = LAp.A00((AnonymousClass469) C272118f.A01(16407), C273518x.A00(131563), 13);
        } catch (Exception e) {
            c1fj = new C1FJ(new OperationResult(e));
        }
        O4U o4u = new O4U();
        o4u.A00 = c48622NCu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1E6.A0E(o4u, c1fj, AbstractC93734aB.A1F(16449));
        return null;
    }

    public static final Object A1Y(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        ListenableFuture listenableFutureA0h;
        ThreadSummary threadSummaryA05;
        AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        if (abstractC36523HXaA01 instanceof LD7) {
            c03gA0x.element = ((LD7) abstractC36523HXaA01).A02;
            Context context = abstractC36523HXaA01.A00;
            C273418w c273418wA01 = C273318u.A01(context, 100133);
            ThreadKey threadKeyA0A = ThreadKey.A0A(Long.parseLong(String.valueOf(AbstractC44810L6p.A0e(c44871L9k, 0))));
            InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(1)).A00;
            if (interfaceC44543KyP != null) {
                String str = ((ViewerContext) C273318u.A05(context, 66264)).mUserId;
                C24750yX.A0C(str);
                DialogInterfaceOnClickListenerC34456GTl dialogInterfaceOnClickListenerC34456GTl = new DialogInterfaceOnClickListenerC34456GTl(3, c03gA0x, UserKey.A00(C18O.A0c(str)), threadKeyA0A, C273318u.A01(context, 100156), c36624HaZ, interfaceC44543KyP);
                Executor executorA17 = ECI.A17();
                FUT fut = (FUT) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 99302);
                C34820Gfu c34820GfuA01 = ((GDQ) C273318u.A05(context, 82473)).A01(context, 2132024798);
                c34820GfuA01.ABM();
                CallerContext callerContextA0B = CallerContext.A0B("MSGBloksIXTLeaveGroupImplementation");
                C2BG c2bg = C2BG.A00;
                C24750yX.A0G(c2bg, 2);
                C32630FSc c32630FSc = fut.A01;
                C0M4 c0m4 = fut.A00;
                Object objA01 = C272118f.A01(67386);
                C24750yX.A0G(c32630FSc, 1);
                C24750yX.A0G(c0m4, 2);
                C24750yX.A0G(objA01, 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession = c32630FSc.A00;
                C36611i3 c36611i3 = (C36611i3) AbstractC29061Hl.A06(fbUserSession, 16671);
                if (!C36611i3.A00(c36611i3, threadKeyA0A).Bbv(threadKeyA0A, 0) || (threadSummaryA05 = c36611i3.A05(threadKeyA0A)) == null) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable(C18M.A00(186), new FetchThreadParams(EnumC28211Dd.A04, null, ThreadCriteria.A02.A00(threadKeyA0A), null, 20, 0L, false, false, false, false, true));
                    try {
                        listenableFutureA0h = C2AA.A02(new L7T((Function1) HKT.A00, 19), C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContextA0B, (BlueServiceOperationFactory) AbstractC272018e.A05(65947), C18M.A00(421), -251809711), true), C26G.A01);
                    } catch (Throwable th) {
                        listenableFutureA0h = AbstractC165617oR.A0h(th);
                    }
                } else {
                    listenableFutureA0h = new C1FJ(threadSummaryA05);
                }
                if (!c2bg.equals(c2bg)) {
                    listenableFutureA0h = AbstractC33076FjY.A00(c2bg, listenableFutureA0h);
                }
                C4E6 c4e6A03 = C4E6.A03(AbstractC48372Be.A00(c0m4, listenableFutureA0h, "OpFetchCommunityChannel failed", "OpFetchCommunityChannel failed", new C36188HIk(objA01, 1)));
                C24750yX.A0C(c4e6A03);
                C1E6.A0E(new C30357EJp(13, context, dialogInterfaceOnClickListenerC34456GTl, c34820GfuA01, c273418wA01), c4e6A03, executorA17);
                return null;
            }
        }
        return null;
    }

    public static final Object A1Z(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Map map;
        String strA0H;
        String str;
        AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
        HTZ htz = (HTZ) AbstractC44810L6p.A0e(c44871L9k, 0);
        if (htz == null) {
            return null;
        }
        Object objA01 = c44871L9k.A01();
        HYD hyd = objA01 instanceof HYD ? (HYD) objA01 : null;
        int i = htz.getInt(40, -1);
        if (i == -1) {
            return null;
        }
        Object objA00 = AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, htz.A0B());
        if (!(objA00 instanceof Map) || (map = (Map) objA00) == null || (strA0H = htz.A0H()) == null) {
            return null;
        }
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A00 = i;
        c48198Mvn.A04 = hyd;
        C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
        LGO lgo = new LGO(null, null, null, null, null, null, null, null, null, AnonymousClass001.A0t(), map, null, null, -1, i, -1L, -1L, false, false);
        String strA0I = htz.A0I();
        Context context = abstractC36523HXaA01.A00;
        EnumC36980HgU enumC36980HgU = EnumC36980HgU.A04;
        Integer num = C0RG.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C44944LDo c44944LDoA00 = NO5.A00(context);
        if (c44944LDoA00 == null) {
            throw AnonymousClass001.A0P("Cannot replace without an existing bottom sheet.");
        }
        InterfaceC50568OZd interfaceC50568OZdA01 = NP3.A01(context, lgo, NP3.A00(c44944LDoA00), hyd, c49946O5f, strA0H);
        C49954O5r c49954O5r = c44944LDoA00.A04;
        LDX ldx = c49954O5r.A00;
        Context context2 = (Context) c49954O5r.A02.invoke();
        C24750yX.A0G(context2, 0);
        Deque deque = ldx.A0O;
        if (deque.isEmpty() || ldx.A02 == null) {
            str = "Cannot replace from an empty bottom sheet.";
        } else {
            C44937LDf c44937LDf = (C44937LDf) deque.peekFirst();
            if (c44937LDf == null) {
                str = "Invalid screen state. Cannot have a null screen.";
            } else {
                if (strA0I == null || C44937LDf.A00(c44937LDf, strA0I)) {
                    C44935LDd c44935LDd = new C44935LDd(enumC36980HgU);
                    C24750yX.A0G(C44945LDp.A05, 0);
                    ldx.A0A(context2, interfaceC50568OZdA01, new C44933LDb(C44943LDn.A02(num), c44935LDd));
                    ldx.A0B(c44937LDf.A03.Abw());
                    return null;
                }
                if (deque.isEmpty()) {
                    str = "Attempting to replace a Screen when the stack is empty. The new screen was not added.";
                } else {
                    LDX.A04(ldx, interfaceC50568OZdA01);
                    Iterator it = deque.iterator();
                    C24750yX.A0C(it);
                    int i2 = 0;
                    while (it.hasNext()) {
                        C44937LDf c44937LDf2 = (C44937LDf) it.next();
                        if (C44937LDf.A00(c44937LDf2, strA0I)) {
                            NH1 nh1 = c44937LDf2.A01;
                            ArrayList arrayListA0v = AnonymousClass001.A0v(deque);
                            arrayListA0v.set(i2, new C44937LDf(interfaceC50568OZdA01, nh1, null));
                            deque.clear();
                            deque.addAll(arrayListA0v);
                            return null;
                        }
                        i2++;
                    }
                    str = "Attempting to replace a Screen with an invalid screen ID. The new screen was not added.";
                }
            }
        }
        AbstractC36971HgL.A02("CDSBloksBottomSheetDelegate", str);
        return null;
    }

    public static final Object A1a(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        AbstractC44953LDy.A01(c36624HaZ);
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz = (HTZ) objA02;
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
        Object objA022 = c44871L9k.A02(2);
        C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA022;
        Object objA023 = c44871L9k.A02(3);
        C24750yX.A0K(objA023, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz2 = (HTZ) objA023;
        String strA14 = AbstractC44812L6r.A14(c44871L9k, 4);
        String strA11 = AbstractC22357AkI.A11(htz2, "", 38);
        String strA0E = htz2.A0E();
        String strA2M = A2M(htz2, "");
        CowatchShareSheetOptions cowatchShareSheetOptions = new CowatchShareSheetOptions();
        cowatchShareSheetOptions.A02 = strA11;
        cowatchShareSheetOptions.A00 = strA0E;
        cowatchShareSheetOptions.A01 = strA2M;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0E2 = htz.A0E();
        String strA0F = htz.A0F();
        Context context = ((C118825ig) objA01).A00;
        C24750yX.A0C(context);
        if (!C24750yX.areEqual(str, "call")) {
            if (C24750yX.areEqual(str, "message")) {
                throw new C25040zi("Precall Discovery send is not supported.");
            }
            throw AbstractC10760Rg.A04("Unknown Precall Discovery action: ", str);
        }
        Integer num = C0RG.A01;
        C18P.A1I(strA14, num);
        CowatchShareModel cowatchShareModel = new CowatchShareModel();
        cowatchShareModel.A03 = strA14;
        cowatchShareModel.A01 = num;
        cowatchShareModel.A00 = cowatchShareSheetOptions;
        cowatchShareModel.A02 = strA0F;
        cowatchShareModel.A04 = strA0E2;
        cowatchShareModel.A05 = null;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putString("ShareType", ECE.A00(380));
        bundleA07.putParcelable("parcelable_share_extras", cowatchShareModel);
        new C15450fI(new C16070gR("com.facebook.orca.notify.SECURE_VIEW", 0, bundleA07)).Bd4(context, AbstractC93734aB.A0H("fb-messenger://share"));
        return null;
    }

    public static final Object A1b(C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Integer num;
        String path;
        AbstractC44953LDy.A01(c36624HaZ);
        C273418w c273418wA00 = C273318u.A00(115547);
        C273418w c273418wA002 = C273518x.A00(131280);
        C1Ed c1EdA06 = C1CO.A06();
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
        C118825ig c118825ig = (C118825ig) objA02;
        String strA2P = A2P(c44871L9k, 1);
        Object objA022 = c44871L9k.A02(2);
        C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Number");
        int iA01 = AnonymousClass001.A01(objA022);
        Object objA023 = c44871L9k.A02(3);
        C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Number");
        int iA012 = AnonymousClass001.A01(objA023);
        List list = c44871L9k.A00;
        InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 4);
        InterfaceC44543KyP interfaceC44543KyPA0K2 = A0K(list, 5);
        C44899LBa c44899LBa = C44899LBa.A01;
        Uri uriA01 = AbstractC44900LBb.A01(AbstractC93734aB.A0F(strA2P), false);
        if (c1EdA06.Ac4(18309445583262450L) && (path = uriA01.getPath()) != null) {
            C0MD c0md = new C0MD();
            c0md.A0H(path);
            c0md.A0I("image/");
            c0md.A0A();
        }
        Context context = c118825ig.A00;
        String string = uriA01.toString();
        N2L n2l = new N2L(c273418wA00, c118825ig, c36624HaZ, interfaceC44543KyPA0K, interfaceC44543KyPA0K2);
        int i = iA012;
        try {
            if (iA012 <= 0 || iA01 <= 0) {
                n2l.A01(C0RG.A01);
                return null;
            }
            Uri uriA04 = C0C4.A04(string);
            String path2 = uriA04.getPath();
            if (path2 == null) {
                n2l.A01(C0RG.A01);
                return null;
            }
            File fileA0G = AnonymousClass001.A0G(path2);
            boolean z = C54098Qox.A0u;
            C54098Qox c54098Qox = new C54098Qox(fileA0G.getCanonicalPath());
            String strA00 = AbstractC36434HSp.A00(2);
            int iA0V = c54098Qox.A0V(strA00, 0);
            if (iA0V == 6 || iA0V == 8) {
                i = iA01;
                iA01 = iA012;
            }
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriA04);
            if (inputStreamOpenInputStream == null) {
                n2l.A01(C0RG.A0C);
                return null;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                Rect rect = new Rect(0, 0, options.outWidth, options.outHeight);
                inputStreamOpenInputStream.close();
                int iWidth = rect.width();
                int iHeight = rect.height();
                if (iWidth <= 0 || iHeight <= 0) {
                    n2l.A01(C0RG.A01);
                    return null;
                }
                if (iWidth <= iA01 && iHeight <= i) {
                    n2l.A00(uriA04);
                    return null;
                }
                Rect rect2 = new Rect(0, 0, iA01, i);
                double dMax = Math.max((rect.width() * 1.0d) / rect2.width(), (rect.height() * 1.0d) / rect2.height());
                Rect rect3 = new Rect(0, 0, (int) (rect.width() / dMax), (int) (rect.height() / dMax));
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriA04);
                Bitmap bitmapCreateScaledBitmap = null;
                if (inputStreamOpenInputStream != null) {
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                        if (bitmapDecodeStream != null) {
                            int iWidth2 = rect3.width();
                            int iHeight2 = rect3.height();
                            AbstractC11090Sv.A00(bitmapDecodeStream);
                            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, iWidth2, iHeight2, true);
                        }
                        inputStreamOpenInputStream.close();
                        if (bitmapCreateScaledBitmap != null) {
                            File fileA08 = ((L9S) C273418w.A0D(c273418wA002)).A08(C0RG.A00, "BloksMedia_", ".jpg");
                            if (fileA08 == null) {
                                n2l.A01(C0RG.A0C);
                                return null;
                            }
                            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA08);
                            try {
                                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStreamA0b);
                                fileOutputStreamA0b.flush();
                                fileOutputStreamA0b.close();
                                C54098Qox c54098Qox2 = new C54098Qox(fileA08.getCanonicalPath());
                                int iA0V2 = new C54098Qox(fileA0G.getCanonicalPath()).A0V(strA00, 0);
                                if (iA0V2 != 0) {
                                    c54098Qox2.A0Y(strA00, String.valueOf(iA0V2));
                                    c54098Qox2.A0X();
                                }
                                n2l.A00(Uri.fromFile(fileA08));
                                return null;
                            } finally {
                            }
                        }
                    } finally {
                    }
                }
                n2l.A01(C0RG.A0C);
                return null;
            } finally {
            }
        } catch (FileNotFoundException unused) {
            num = C0RG.A00;
            n2l.A01(num);
            return null;
        } catch (IOException unused2) {
            num = C0RG.A0C;
            n2l.A01(num);
            return null;
        } catch (SecurityException unused3) {
            num = C0RG.A01;
            n2l.A01(num);
            return null;
        }
    }

    public static final Object A1c(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
        Context context = abstractC36523HXaA01.A00;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        MigColorScheme migColorScheme = abstractC36523HXaA01.A02.A01;
        String str = (String) c44871L9k.A00();
        String str2 = (String) c44871L9k.A02(1);
        List list = c44871L9k.A00;
        String strA0i = AbstractC44811L6q.A0i(list, 2);
        String strA0i2 = AbstractC44811L6q.A0i(list, 3);
        Object obj = list.get(4);
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        Set setEntrySet = ((Map) obj).entrySet();
        ArrayList arrayListA1S = AnonymousClass177.A1S(setEntrySet);
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String strA0i3 = AnonymousClass001.A0i(entryA13);
            C46873MTx c46873MTx = new C46873MTx();
            c46873MTx.A01 = strA0j;
            c46873MTx.A00 = null;
            c46873MTx.A02 = strA0i3;
            c46873MTx.A03 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1S.add(c46873MTx);
        }
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 5);
        InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 6);
        String strA0i4 = AbstractC44811L6q.A0i(list, 9);
        Integer num = (Integer) list.get(10);
        Integer num2 = (Integer) list.get(11);
        ViewOnClickListenerC48814NbR viewOnClickListenerC48814NbR = ViewOnClickListenerC48814NbR.A00;
        C51q c51qA00 = ((C51p) AbstractC272018e.A05(49243)).A00(context);
        String[] strArr = AbstractC105624xc.A00;
        if (c51qA00.BRi(strArr)) {
            C42007Jtf.A03(viewOnClickListenerC48814NbR, c41681s6A0L, migColorScheme, C18N.A0d(arrayListA1S), num, num2, str, str2, strA0i2, strA0i, strA0i4);
            AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyPA00);
            return null;
        }
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = 1;
        c6f3.A05 = true;
        c51qA00.AHe(new RequestPermissionsConfig(c6f3), new C49800Nzd(viewOnClickListenerC48814NbR, c41681s6A0L, migColorScheme, c36624HaZ, interfaceC44543KyPA00, interfaceC44543KyPA002, num, num2, str, str2, strA0i2, strA0i, strA0i4, arrayListA1S), strArr);
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A1d(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        C7c1 c6it;
        C6IC c6icA07;
        C138396dy c138396dy;
        C131276Fw c131276Fw = (C131276Fw) C272118f.A01(66885);
        Object objA01 = c44871L9k.A01();
        AbstractC44810L6p.A1J(objA01);
        String str = (String) objA01;
        C167227rv c167227rvA09 = A09(c131276Fw, c36624HaZ.A03, A0G(c44871L9k, 2));
        C24750yX.A0G(c167227rvA09, 0);
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1714437718:
                if (str.equals("hide_captions")) {
                    C138396dy c138396dy2 = new C138396dy();
                    c138396dy2.A00 = false;
                    c138396dy = c138396dy2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c6it = c138396dy;
                    c6icA07 = c167227rvA09.A07();
                    if (c6icA07 == null) {
                        c6icA07.A0A(c6it);
                        break;
                    }
                }
                break;
            case -840405966:
                if (str.equals("unmute")) {
                    c6it = new C6IT(EnumC105054wK.A2g, false);
                    c6icA07 = c167227rvA09.A07();
                    if (c6icA07 == null) {
                    }
                }
                break;
            case 3363353:
                if (str.equals("mute")) {
                    c6it = new C6IT(EnumC105054wK.A2g, true);
                    c6icA07 = c167227rvA09.A07();
                    if (c6icA07 == null) {
                    }
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    c6it = new C6JU(EnumC105054wK.A2g, -1);
                    c6icA07 = c167227rvA09.A07();
                    if (c6icA07 == null) {
                    }
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    c6it = new C6IF(EnumC105054wK.A2g);
                    c6icA07 = c167227rvA09.A07();
                    if (c6icA07 == null) {
                    }
                }
                break;
            case 1690109519:
                if (str.equals("show_captions")) {
                    C138396dy c138396dy3 = new C138396dy();
                    c138396dy3.A00 = true;
                    c138396dy = c138396dy3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c6it = c138396dy;
                    c6icA07 = c167227rvA09.A07();
                    if (c6icA07 == null) {
                    }
                }
                break;
        }
        return null;
    }

    public static final Object A1e(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        LiveData liveDataSwitchMap;
        AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
        if (!(abstractC36523HXaA01 instanceof LD7)) {
            return null;
        }
        C273418w c273418wA01 = C273318u.A01(abstractC36523HXaA01.A00, 115547);
        Fragment fragment = ((LD7) abstractC36523HXaA01).A01;
        List list = c44871L9k.A00;
        Object obj = list.get(0);
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj2;
        String strA0i = AbstractC44811L6q.A0i(list, 3);
        Map mapA0E = (Map) list.get(4);
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 5);
        InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 6);
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        AbstractC165627oS.A1R(str2, str, 3);
        MZW mzw = new MZW();
        mzw.A00 = strA0i;
        mzw.A01 = str2;
        mzw.A02 = str;
        mzw.A03 = mapA0E;
        Bundle bundleA07 = ECG.A07();
        String str3 = mzw.A00;
        if (str3 != null) {
            bundleA07.putString("AUTH_METHOD_TYPE", str3);
        }
        String str4 = mzw.A01;
        bundleA07.putString("PAYMENT_TYPE", str4);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        bundleA07.putParcelable("logger_data", new FBPayLoggerData(null, str4, mzw.A02, null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x)));
        Map map = mzw.A03;
        Object obj3 = map.get("capabilities");
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        bundleA07.putStringArray("PTT_UTIL_CAP_NAMES", C18N.A1b((List) obj3, 0));
        if ("PAYPAL_ACCESS_TOKEN".equals(str3)) {
            bundleA07.putBoolean("AUTH_FLOW_UTIL_SHOULD_OPEN_PAYPAL_LOGIN_DIRECTLY", true);
            Object obj4 = map.get("secret_value");
            C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.String");
            String str5 = (String) obj4;
            Object obj5 = map.get("credential_id");
            C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.String");
            String str6 = (String) obj5;
            C24750yX.A0G(str3, 6);
            Bundle bundle = new Bundle(bundleA07);
            bundle.putString("AUTH_METHOD_TYPE", str3);
            AbstractC48731NOc.A03("CONNECT_FROM_CHECKOUT_PAYPAL_VERIFICATION", bundle);
            if (!TextUtils.isEmpty(str6)) {
                bundle.putString("CREDENTIAL_ID", str6);
            }
            if (!TextUtils.isEmpty(str5)) {
                bundle.putString("PAYPAL_LOGIN_URL", str5);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("PAYPAL_HIDDEN_EMAIL", null);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("CARD_INFO", null);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("NONCE", null);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("THREE_DS_URL", null);
            }
            MPX mpx = new MPX();
            mpx.A00 = bundle;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            NNO nnoA02 = C95914eP.A09().A02(fragment);
            Object obj6 = map.get(AbstractC36434HSp.A00(416));
            C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.String");
            String str7 = (String) obj6;
            Object objA0E = map.get("ptt_payload");
            if (objA0E == null) {
                objA0E = C05A.A0E();
            }
            liveDataSwitchMap = nnoA02.A02(mpx, objA0E, str7);
        } else {
            AbstractC48731NOc.A03("VERIFY_PIN_TO_PAY", bundleA07);
            AbstractC48731NOc.A04("VERIFY_PIN", bundleA07);
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            if ("PIN".equals(str3)) {
                LLt lLt = (LLt) C95914eP.A09().A01().create(LLt.class);
                ECG.A1D(lLt.A03, mediatorLiveData, new C36872Heh(mediatorLiveData, 15), 32);
                ECG.A1D(lLt.A04, mediatorLiveData, new C36872Heh(mediatorLiveData, 16), 32);
                lLt.A02(bundleA07, null);
                Object obj7 = map.get("secret_value");
                C24750yX.A0K(obj7, "null cannot be cast to non-null type kotlin.String");
                lLt.A03((String) obj7);
            } else if ("CSC".equals(str3)) {
                LLr lLr = (LLr) C95914eP.A09().A01().create(LLr.class);
                ECG.A1D(lLr.A03, mediatorLiveData, new C36872Heh(mediatorLiveData, 17), 32);
                ECG.A1D(lLr.A04, mediatorLiveData, new C36872Heh(mediatorLiveData, 18), 32);
                Object obj8 = map.get("credential_id");
                C24750yX.A0K(obj8, "null cannot be cast to non-null type kotlin.String");
                bundleA07.putString("CREDENTIAL_ID", (String) obj8);
                lLr.A02(bundleA07);
                Object obj9 = map.get("secret_value");
                C24750yX.A0K(obj9, "null cannot be cast to non-null type kotlin.String");
                lLr.A09 = (String) obj9;
                lLr.A04.postValue(null);
                if (!TextUtils.isEmpty(lLr.A09) && lLr.A09.length() == lLr.A01()) {
                    LLr.A00(lLr);
                }
            } else {
                mediatorLiveData.setValue(NPO.A02(null));
            }
            liveDataSwitchMap = Transformations.switchMap(mediatorLiveData, new C36646Hav(0, mzw, bundleA07));
        }
        C48886Nci c48886Nci = new C48886Nci(0, c36624HaZ, interfaceC44543KyPA002, interfaceC44543KyPA00, c273418wA01);
        C24750yX.A0G(liveDataSwitchMap, 0);
        liveDataSwitchMap.observe(fragment, new C48897Nct(liveDataSwitchMap, (Observer) c48886Nci, 19));
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:377:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x02d5 A[PHI: r6
      0x02d5: PHI (r6v11 long) = (r6v9 long), (r6v12 long) binds: [B:378:0x02b8, B:385:0x02d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:560:0x01b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:567:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:569:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.AbstractMap, java.util.HashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1f(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        Object arrayList;
        String string;
        C36443HSz c36443HSzA0Y;
        Bitmap bitmapA00;
        Bitmap bitmapA002;
        long jA07;
        String str;
        QuicksilverActivity quicksilverActivity;
        C0M4 c0m4;
        C44944LDo c44944LDoA00;
        long jA072;
        Context context;
        MGJ mgj;
        NMy nMy;
        switch (i) {
            case 18459:
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig != null) {
                    Context context2 = c118825ig.A00;
                    C24750yX.A0C(context2);
                    ComponentCallbacks2 componentCallbacks2A07 = AbstractC44812L6r.A07(context2);
                    if ((componentCallbacks2A07 instanceof OS9) && (c0m4 = (quicksilverActivity = (QuicksilverActivity) ((OS9) componentCallbacks2A07)).A07) != null) {
                        AbstractC44810L6p.A0Q(c0m4).A0M(true);
                        QuicksilverActivity.A1K(quicksilverActivity);
                        return null;
                    }
                }
                return null;
            case 18460:
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null) {
                    return null;
                }
                return A0s(c118825ig2);
            case 19143:
                C272118f.A01(115635);
                return null;
            case 19149:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA00 = C273318u.A00(115547);
                C273418w c273418wA002 = C273318u.A00(135);
                if (abstractC36523HXaA01 instanceof LD7) {
                    return A0g(abstractC36523HXaA01, c273418wA002, c273418wA00, c36624HaZ, c44871L9k);
                }
                return null;
            case 19151:
                return A1b(c36624HaZ, c44871L9k);
            case 19156:
                C50e c50e = AbstractC47475Mik.A00;
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C57261Sjt c57261SjtA08 = AbstractC47475Mik.A00.A08(C1BN.A06(interfaceC90234Iy), (String) objA02);
                if (c57261SjtA08 == null) {
                    return "";
                }
                str = c57261SjtA08.A03;
                return str != null ? "" : str;
            case 19157:
                C50e c50e2 = AbstractC47476Mil.A00;
                Object objA022 = c44871L9k.A02(0);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                Context contextA002 = FbInjector.A00();
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C57261Sjt c57261SjtA082 = AbstractC47476Mil.A00.A08(C1BN.A06(interfaceC90234Iy2), (String) objA022);
                if (c57261SjtA082 == null) {
                    return "";
                }
                str = c57261SjtA082.A02;
                if (str != null) {
                }
                break;
            case 19162:
                C50e c50e3 = AbstractC47477Mim.A00;
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.String");
                AbstractC47477Mim.A00.A0E((String) objA023);
                return null;
            case 19171:
                jA07 = C05E.A01().A07(C0RG.A00);
                return Long.valueOf(jA07);
            case 19176:
                Object objA00 = c44871L9k.A00();
                C24750yX.A0K(objA00, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz = (HTZ) objA00;
                String strA0G = htz.A0G();
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 != null) {
                    return A0t(c118825ig3, c36624HaZ, htz, strA0G);
                }
                return null;
            case 19185:
                Object objA002 = c44871L9k.A00();
                C24750yX.A0K(objA002, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                String strA0E = ((HTZ) objA002).A0E();
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (strA0E != null) {
                    return A1E(c118825ig4, strA0E);
                }
                C18O.A0M().A0B(c118825ig4 != null ? c118825ig4.A00 : null, null);
                return null;
            case 19187:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                int iNextInt = new Random().nextInt();
                C0M4 c0m42 = NKS.A00.A00;
                C0M4 c0m43 = ((C44894LAn) c0m42.get()).A00;
                ((QuickPerformanceLogger) c0m43.get()).markerStart(537738084, iNextInt, true);
                ((QuickPerformanceLogger) c0m43.get()).isMarkerOn(537738084, iNextInt);
                ((C44894LAn) c0m42.get()).A00(537738084, iNextInt, "parse_parameters_start");
                C0M4 c0m44 = NKS.A01.A00;
                ((NMC) c0m44.get()).A06(false);
                ((NMC) c0m44.get()).A03("caa_login");
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 != null) {
                    return A0o(c0m42, c0m42, c118825ig5, c36624HaZ, c44871L9k, abstractC36523HXaA012, iNextInt);
                }
                NKS.A00("null_param_androidContext", iNextInt);
                return null;
            case 19190:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                int iNextInt2 = new Random().nextInt();
                C0M4 c0m45 = NKO.A00.A00;
                C0M4 c0m46 = ((C44894LAn) c0m45.get()).A00;
                ((QuickPerformanceLogger) c0m46.get()).markerStart(537729057, iNextInt2, true);
                ((QuickPerformanceLogger) c0m46.get()).isMarkerOn(537729057, iNextInt2);
                ((C44894LAn) c0m45.get()).A00(537729057, iNextInt2, "parse_parameters_start");
                HTZ htz2 = (HTZ) c44871L9k.A00.get(0);
                if (htz2 != null) {
                    return A0f(abstractC36523HXaA013, c0m45, c36624HaZ, htz2, c44871L9k, iNextInt2);
                }
                NKO.A00("null_param_syncScreenOptions", iNextInt2);
                return null;
            case 19195:
                Context context3 = AbstractC44953LDy.A01(c36624HaZ).A00;
                C37931kS c37931kS = (C37931kS) C273318u.A05(context3, 16682);
                C3LI c3li = (C3LI) AbstractC272018e.A05(101391);
                Integer num = C0RG.A0C;
                c3li.A01(num);
                c37931kS.A05(context3, AbstractC44953LDy.A00(c36624HaZ), num, "", "", false, false);
                return null;
            case 19196:
                Context context4 = AbstractC44953LDy.A01(c36624HaZ).A00;
                boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(66275)).booleanValue();
                AbstractC44953LDy.A00(c36624HaZ);
                return zBooleanValue ? A0X(context4) : A0Y(context4);
            case 19197:
                Context context5 = AbstractC44953LDy.A01(c36624HaZ).A00;
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A01()).A00;
                if (interfaceC44543KyP == null) {
                    return null;
                }
                return A0Z(context5, c36624HaZ, interfaceC44543KyP);
            case 19200:
                Context context6 = AbstractC44953LDy.A01(c36624HaZ).A00;
                String str2 = (String) c44871L9k.A00.get(2);
                AbstractC48586NBb.A00 = c36624HaZ;
                C070909i c070909iA05 = C09a.A00().A05();
                float f = CropActivity.A02;
                C44899LBa c44899LBa = C44899LBa.A01;
                Uri uriA04 = C0C4.A04(str2);
                C24750yX.A0C(uriA04);
                Uri uriA01 = AbstractC44900LBb.A01(uriA04, true);
                Intent intent = new Intent(context6, (Class<?>) CropActivity.class);
                intent.putExtra("", uriA01);
                c070909iA05.A0B(context6, intent);
                return null;
            case 19201:
                Context context7 = AbstractC44953LDy.A01(c36624HaZ).A00;
                AbstractC48586NBb.A00 = c36624HaZ;
                C36443HSz c36443HSz = new C36443HSz();
                Uri uri = NLT.A06.A00;
                String strEncodeToString = null;
                if (uri != null && (bitmapA002 = NLT.A00(context7, uri)) != null) {
                    strEncodeToString = Base64.encodeToString(AbstractC44813L6s.A1Y(bitmapA002), 0);
                }
                AbstractC48586NBb.A00(AbstractC44810L6p.A0a(c36443HSz, strEncodeToString, 0), 40);
                return null;
            case 19202:
                Context context8 = AbstractC44953LDy.A01(c36624HaZ).A00;
                AbstractC48586NBb.A00 = c36624HaZ;
                NLT nlt = NLT.A06;
                if (nlt.A04) {
                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    Uri uri2 = nlt.A01;
                    if (uri2 == null) {
                        uri2 = nlt.A00;
                    }
                    string = null;
                    if (uri2 != null && (bitmapA00 = NLT.A00(context8, uri2)) != null) {
                        string = Base64.encodeToString(AbstractC44813L6s.A1Y(bitmapA00), 0);
                    }
                } else {
                    Uri uri3 = nlt.A01;
                    if (uri3 == null && (uri3 = nlt.A00) == null) {
                        string = null;
                    } else {
                        C44899LBa c44899LBa2 = C44899LBa.A01;
                        string = AbstractC44900LBb.A00(uri3).toString();
                    }
                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                }
                AbstractC48586NBb.A00(AbstractC44810L6p.A0a(c36443HSzA0Y, string, 0), 36);
                return null;
            case 19212:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Object objA025 = c44871L9k.A02(1);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue = ((Number) objA025).floatValue();
                boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(2));
                C22873At5 c22873At5 = (C22873At5) HYL.A06((HTZ) objA024, A0A(c36624HaZ, c44871L9k, 3));
                if (c22873At5 == null) {
                    return null;
                }
                Context context9 = HY0.A00().A00;
                C24750yX.A0C(context9);
                int iA00 = (int) AbstractC41124JcZ.A00(context9, fFloatValue);
                if (!C2IO.A03()) {
                    throw AnonymousClass001.A0T("setXOffset cannot be called from a background thread.");
                }
                if (!C2IO.A03()) {
                    throw AnonymousClass001.A0T("Cannot getScroll off the main thread!");
                }
                C22873At5.A00(c22873At5, iA00 - c22873At5.A02.A04, 0, zA01);
                return null;
            case 19255:
                Context context10 = AbstractC44953LDy.A01(c36624HaZ).A00;
                String str3 = (String) c44871L9k.A00.get(1);
                C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                C24750yX.A0G(context10, 0);
                Intent intentPutExtra = new Intent(context10, (Class<?>) SwitchAccountActivity.class).putExtra("extra_account_switch_redirect_source", EEG.A05.sourceName).putExtra("extra_account_switch_target_uid", str3);
                C24750yX.A0C(intentPutExtra);
                C09a.A00().A05().A0B(context10, intentPutExtra);
                return null;
            case 19509:
                AbstractC36523HXa abstractC36523HXaA014 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA014 instanceof LD7) {
                    return A0k(abstractC36523HXaA014, c36624HaZ, c44871L9k);
                }
                return null;
            case 19519:
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 == null || c118825ig6.A00 == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA2N = A2N(c44871L9k);
                C48c c48cEdit = C18P.A0W().edit();
                c48cEdit.CkF(C1E9.A0e, strA2N);
                c48cEdit.commitImmediately();
                return null;
            case 19528:
                jA07 = System.currentTimeMillis();
                return Long.valueOf(jA07);
            case 19535:
                C118825ig c118825igA02 = AbstractC44953LDy.A02(c36624HaZ);
                C48957Ne1 c48957Ne1 = new C48957Ne1(c44871L9k, 3);
                C36687Hba c36687Hba = C36687Hba.A03;
                Context context11 = c118825igA02.A00;
                C24750yX.A0C(context11);
                c36687Hba.A05(context11, new C41737Jmi(false, false), c48957Ne1, c118825igA02, null);
                return null;
            case 19538:
                AbstractC36523HXa abstractC36523HXaA015 = AbstractC44953LDy.A01(c36624HaZ);
                ClipData clipDataNewPlainText = ClipData.newPlainText(null, (String) c44871L9k.A00.get(0));
                Object systemService = abstractC36523HXaA015.A00.getSystemService("clipboard");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
                return null;
            case 19540:
                C48345Mzi c48345Mzi = (C48345Mzi) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 131657);
                C47782MoA c47782MoA = c48345Mzi.A00;
                if (c47782MoA != null) {
                    c47782MoA.A00.finish();
                }
                c48345Mzi.A00();
                return null;
            case 19541:
                HTZ htz3 = (HTZ) c44871L9k.A02(0);
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 == null) {
                    throw AnonymousClass001.A0O();
                }
                C36979HgT c36979HgT = (C36979HgT) AbstractC22353AkE.A0s(htz3, c118825ig7);
                InterfaceC76573fZ interfaceC76573fZ = c36979HgT.A00;
                return Float.valueOf(interfaceC76573fZ != null ? interfaceC76573fZ.B7m() : c36979HgT.A01.A00);
            case 19543:
                HTZ htz4 = (HTZ) c44871L9k.A02(0);
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 == null) {
                    throw AnonymousClass001.A0O();
                }
                C36979HgT c36979HgT2 = (C36979HgT) AbstractC22353AkE.A0s(htz4, c118825ig8);
                InterfaceC76573fZ interfaceC76573fZ2 = c36979HgT2.A00;
                if (interfaceC76573fZ2 == null) {
                    c36979HgT2.A01.A04 = false;
                } else {
                    interfaceC76573fZ2.pause();
                }
                return C0Es.A00;
            case 19894:
                int i2 = 0;
                List list = c44871L9k.A00;
                Number number = (Number) list.get(0);
                Number number2 = (Number) list.get(1);
                List list2 = (List) list.get(2);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                arrayList = AnonymousClass001.A0w();
                for (Object obj : list2) {
                    if (i2 < number2.intValue()) {
                        AbstractC93734aB.A1T(obj, arrayList, number.longValue() + 1);
                    } else {
                        arrayList.put(obj, number);
                    }
                    i2++;
                }
                return arrayList;
            case 19956:
                AbstractC44953LDy.A01(c36624HaZ);
                Object objA003 = c44871L9k.A00();
                C24750yX.A0K(objA003, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) objA003;
                InterfaceC44543KyP interfaceC44543KyPA01 = LDQ.A01(c44871L9k.A00.get(1));
                C271918d c271918d = new C271918d(131712);
                switch (str4.hashCode()) {
                    case -1348905847:
                        if (str4.equals("DISMISSED")) {
                            mgj = MGJ.A05;
                            nMy = NMy.A00;
                            C47895Mq5 c47895Mq5 = new C47895Mq5(c36624HaZ, interfaceC44543KyPA01);
                            C47829Mow c47829Mow = (C47829Mow) c271918d.get();
                            synchronized (nMy) {
                                NL5.A00.A01(c47829Mow, C0RG.A00, C05A.A0E(), new C22472AmC(43, c47895Mq5, mgj, c36624HaZ));
                            }
                            return null;
                        }
                        return null;
                    case 1951623110:
                        if (str4.equals("BACKED")) {
                            mgj = MGJ.A03;
                            nMy = NMy.A00;
                            C47895Mq5 c47895Mq52 = new C47895Mq5(c36624HaZ, interfaceC44543KyPA01);
                            C47829Mow c47829Mow2 = (C47829Mow) c271918d.get();
                            synchronized (nMy) {
                            }
                        }
                        return null;
                    case 1967871671:
                        if (str4.equals("APPROVED")) {
                            mgj = MGJ.A02;
                            nMy = NMy.A00;
                            C47895Mq5 c47895Mq522 = new C47895Mq5(c36624HaZ, interfaceC44543KyPA01);
                            C47829Mow c47829Mow22 = (C47829Mow) c271918d.get();
                            synchronized (nMy) {
                            }
                        }
                        return null;
                    case 2012901275:
                        if (str4.equals("DENIED")) {
                            mgj = MGJ.A04;
                            nMy = NMy.A00;
                            C47895Mq5 c47895Mq5222 = new C47895Mq5(c36624HaZ, interfaceC44543KyPA01);
                            C47829Mow c47829Mow222 = (C47829Mow) c271918d.get();
                            synchronized (nMy) {
                            }
                        }
                        return null;
                    default:
                        return null;
                }
            case 19973:
                Object objA004 = c44871L9k.A00();
                C24750yX.A0K(objA004, "null cannot be cast to non-null type kotlin.String");
                String str5 = (String) objA004;
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) objA01;
                List list3 = c44871L9k.A00;
                String str7 = (String) list3.get(2);
                String str8 = (String) list3.get(3);
                String str9 = (String) list3.get(4);
                Object objA026 = c44871L9k.A02(5);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.String");
                String str10 = (String) objA026;
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) c44871L9k.A02(6)).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A02(7)).A00;
                C24750yX.A0C(interfaceC44543KyP3);
                InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A02(8)).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                InterfaceC44543KyP interfaceC44543KyP5 = ((LDQ) c44871L9k.A02(9)).A00;
                C24750yX.A0C(interfaceC44543KyP5);
                C118825ig c118825ig9 = c36624HaZ.A03;
                if (c118825ig9 == null || (context = c118825ig9.A00) == null) {
                    throw AnonymousClass001.A0O();
                }
                C47829Mow c47829Mow3 = (C47829Mow) AbstractC272018e.A05(131712);
                CEG ceg = new CEG(c36624HaZ, interfaceC44543KyP2, interfaceC44543KyP3, interfaceC44543KyP4, interfaceC44543KyP5);
                synchronized (NMy.A00) {
                    C24750yX.A0G(str6, 1);
                    NL5.A00.A01(c47829Mow3, C0RG.A00, C05A.A0E(), new C50321OMd(context, null, ceg, str5, str6, str7, str8, str9, str10));
                }
                return null;
            case 20052:
                C44894LAn c44894LAn = (C44894LAn) C272118f.A01(131267);
                int iIntValue = ((Number) c44871L9k.A02(0)).intValue();
                int iIntValue2 = ((Number) c44871L9k.A02(1)).intValue();
                HTZ htz5 = (HTZ) c44871L9k.A00.get(2);
                if (htz5 == null) {
                    jA072 = -1;
                    if (htz5 != null) {
                        String string2 = htz5.getString(45);
                        if (string2 != null) {
                            C18N.A0V(c44894LAn.A00).markerLinkPivot(iIntValue, iIntValue2, string2);
                        }
                        String strA0H = htz5.A0H();
                        if (strA0H != null) {
                            AbstractC85643yp.A00(C18N.A0W(c44894LAn.A00), new C85633yo(strA0H, true), TimeUnit.MILLISECONDS, iIntValue, iIntValue2, jA072, true);
                            return null;
                        }
                    }
                } else {
                    if (HTZ.A01(htz5, 35) != null) {
                        return A0d(c44894LAn, c36624HaZ, htz5, c44894LAn, iIntValue2, iIntValue);
                    }
                    InterfaceC44543KyP interfaceC44543KyPA0A = htz5.A0A();
                    if (interfaceC44543KyPA0A != null) {
                        Object objA005 = AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyPA0A);
                        if (objA005 instanceof Number) {
                            jA072 = AnonymousClass001.A07(objA005);
                            if (jA072 > 0) {
                            }
                        }
                    }
                }
                ((QuickPerformanceLogger) c44894LAn.A00.get()).markerStart(iIntValue, iIntValue2, jA072, TimeUnit.MILLISECONDS);
                return null;
            case 20146:
                boolean zA012 = AbstractC36841HeB.A01(c44871L9k.A02(0));
                C118825ig c118825ig10 = c36624HaZ.A03;
                if (c118825ig10 == null) {
                    throw AnonymousClass001.A0O();
                }
                Integer num2 = (Integer) c118825ig10.A01.get(R.id._name_removed__res_0x7f0b025b);
                if (num2 != null) {
                    int iIntValue3 = num2.intValue();
                    Context context12 = c118825ig10.A00;
                    if (iIntValue3 == 16542) {
                        C1Ed c1Ed = AbstractC69233Ew.A00;
                        C24750yX.A0G(context12, 0);
                        if (!zA012 && (c44944LDoA00 = NO5.A00(context12)) != null) {
                            LDX ldx = c44944LDoA00.A01;
                            C36859HeU c36859HeU = ldx.A05;
                            LDY ldy = ldx.A03;
                            if (c36859HeU != null && ldy != null) {
                                C36858HeT c36858HeT = ldx.A06;
                                if (c36858HeT != null) {
                                    c36858HeT.A02.post(new RunnableC44948LDs(c36858HeT));
                                }
                                AbstractC44947LDr.A00(new RunnableC44946LDq(ldx, 8));
                                c36859HeU.A00(ldy, true, false);
                                return null;
                            }
                        }
                    } else if (iIntValue3 != 16700 && iIntValue3 != 16790) {
                        throw C18O.A0T("No implementation bound to key: %s", new Object[]{num2});
                    }
                }
                return null;
            case 20256:
                Object objA027 = c44871L9k.A02(0);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.String");
                Object objA028 = c44871L9k.A02(1);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.String");
                arrayList = new ArrayList();
                String strQuote = Pattern.quote((String) objA028);
                C24750yX.A0C(strQuote);
                for (String str11 : (String[]) new C03L(strQuote).A04((String) objA027, 0).toArray(new String[0])) {
                    arrayList.add(str11);
                }
                return arrayList;
            default:
                return A1m(c36624HaZ, c44871L9k, i);
        }
    }

    public static Object A1g(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) throws NumberFormatException {
        CharSequence charSequenceA01;
        C36894Hf4 c36894Hf4;
        switch (i) {
            case 20287:
                Object obj = c44871L9k.A00.get(0);
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                C36894Hf4 c36894Hf42 = (C36894Hf4) HYL.A06((HTZ) obj, A0A(c36624HaZ, c44871L9k, 1));
                if (c36894Hf42 == null) {
                    return null;
                }
                c36894Hf42.A02();
                return null;
            case 20288:
            case 20295:
            case 20296:
            case 20297:
            case 20298:
            case 20299:
            case 20300:
            case 20301:
            case 20307:
            case 20308:
            case 20309:
            case 20311:
            case 20313:
            case 20317:
            case 20321:
            case 20323:
            case 20325:
            case 20327:
            case 20335:
            case 20337:
            case 20338:
            case 20342:
            case 20343:
            case 20344:
            case 20345:
            case 20346:
            case 20347:
            case 20348:
            case 20349:
            case 20350:
            case 20351:
            case 20352:
            case 20353:
            default:
                return A1k(c36624HaZ, c44871L9k, i);
            case 20289:
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz = (HTZ) objA02;
                Object objA022 = c44871L9k.A02(1);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                String str = (String) objA022;
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig != null && (c36894Hf4 = (C36894Hf4) HYL.A06(htz, c118825ig)) != null) {
                    C24750yX.A0G(str, 0);
                    C2IO.A02(null);
                    TextInputView textInputView = c36894Hf4.A02;
                    if (textInputView != null) {
                        int selectionStart = textInputView.getSelectionStart();
                        int selectionEnd = textInputView.getSelectionEnd();
                        C2IO.A02(null);
                        TextInputView textInputView2 = c36894Hf4.A02;
                        if (textInputView2 != null) {
                            Editable text = textInputView2.getText();
                            if (selectionStart != selectionEnd) {
                                text.replace(selectionStart, selectionEnd, str);
                            } else {
                                text.insert(selectionStart, str);
                            }
                            textInputView2.setText(text);
                            textInputView2.setSelection(selectionStart + str.length());
                            return null;
                        }
                    }
                }
                return null;
            case 20290:
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz2 = (HTZ) objA023;
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null) {
                    throw AnonymousClass001.A0O();
                }
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.Number");
                int iA01 = AnonymousClass001.A01(objA01);
                C36894Hf4 c36894Hf43 = (C36894Hf4) HYL.A06(htz2, c118825ig2);
                if (c36894Hf43 != null) {
                    C2IO.A02(null);
                    TextInputView textInputView3 = c36894Hf43.A02;
                    if (textInputView3 != null) {
                        for (int i2 = 0; i2 < iA01; i2++) {
                            textInputView3.dispatchKeyEvent(new KeyEvent(0, 67));
                        }
                    }
                }
                return null;
            case 20291:
                Object obj2 = c44871L9k.A00.get(0);
                C24750yX.A0C(obj2);
                View viewA05 = ((HTZ) obj2).A05(c36624HaZ.A03);
                if (viewA05 == null) {
                    return null;
                }
                viewA05.clearFocus();
                return null;
            case 20292:
                Object obj3 = c44871L9k.A00.get(0);
                C24750yX.A0C(obj3);
                C28537DcR c28537DcR = (C28537DcR) HYL.A06((HTZ) obj3, A0A(c36624HaZ, c44871L9k, 1));
                if (c28537DcR == null) {
                    throw AnonymousClass001.A0P("Text Input Controller should never be null");
                }
                C25503Bxf.A06(c28537DcR.A01.A0V, c28537DcR.A02);
                return null;
            case 20293:
                return A0I(c36624HaZ, c44871L9k);
            case 20294:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz3 = (HTZ) objA024;
                C118825ig c118825igA0A = A0A(c36624HaZ, c44871L9k, 1);
                String string = null;
                if (!htz3.getBoolean(99, false)) {
                    Object objA06 = HYL.A06(htz3, c118825igA0A);
                    if (objA06 instanceof OXH) {
                        charSequenceA01 = ((OXH) objA06).BIT(htz3);
                        if (charSequenceA01 != null) {
                        }
                        return "";
                    }
                    if (objA06 instanceof C36894Hf4) {
                        charSequenceA01 = ((C36894Hf4) objA06).A01();
                    }
                    string = charSequenceA01.toString();
                    if (string == null) {
                        return "";
                    }
                }
                return string;
            case 20302:
                Object objA025 = c44871L9k.A02(0);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz4 = (HTZ) objA025;
                Object objA026 = c44871L9k.A02(1);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.CharSequence");
                CharSequence charSequence = (CharSequence) objA026;
                Object objA062 = HYL.A06(htz4, A0A(c36624HaZ, c44871L9k, 2));
                if (objA062 instanceof OXH) {
                    ((OXH) objA062).D5J(htz4, charSequence);
                    return null;
                }
                if (!(objA062 instanceof C36894Hf4)) {
                    return null;
                }
                ((C36894Hf4) objA062).A06(charSequence);
                return null;
            case 20303:
                C24750yX.A0K(c44871L9k.A02(0), "null cannot be cast to non-null type com.instagram.common.bloks.component.TextSpanContext");
                return AbstractC36841HeB.A00(((J5O) r1).A00);
            case 20304:
                C24750yX.A0K(c44871L9k.A02(0), "null cannot be cast to non-null type com.instagram.common.bloks.component.TextSpanContext");
                return AbstractC36841HeB.A00(((J5O) r1).A01);
            case 20305:
                C24750yX.A0K(c44871L9k.A02(0), "null cannot be cast to non-null type com.instagram.common.bloks.component.TextSpanContext");
                return AbstractC36841HeB.A00(((J5O) r1).A02);
            case 20306:
                C24750yX.A0K(c44871L9k.A02(0), "null cannot be cast to non-null type com.instagram.common.bloks.component.TextSpanContext");
                return AbstractC36841HeB.A00(((J5O) r1).A03);
            case 20310:
                Object objA027 = c44871L9k.A02(1);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.String");
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 == null) {
                    throw AnonymousClass001.A0O();
                }
                MY5 my5 = (MY5) ((AbstractMap) c118825ig3.A00(R.id._name_removed__res_0x7f0b0251)).get(objA027);
                if (my5 == null) {
                    return null;
                }
                my5.A00();
                return null;
            case 20312:
                Object objA028 = c44871L9k.A02(0);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.String");
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 == null) {
                    throw AnonymousClass001.A0O();
                }
                MY5 my52 = (MY5) ((AbstractMap) c118825ig4.A00(R.id._name_removed__res_0x7f0b0251)).get(objA028);
                if (my52 == null || my52.A04) {
                    return null;
                }
                if (!my52.A06) {
                    my52.A06 = true;
                    my52.A01.removeCallbacks(my52.A03);
                }
                my52.A06 = false;
                my52.A01.postDelayed(my52.A03, my52.A00);
                return null;
            case 20314:
                return A1S(c36624HaZ, c44871L9k);
            case 20315:
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.String");
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 == null) {
                    throw AnonymousClass001.A0O();
                }
                MY5 my53 = (MY5) ((AbstractMap) c118825ig5.A00(R.id._name_removed__res_0x7f0b0251)).get(objA029);
                if (my53 == null) {
                    return null;
                }
                my53.A06 = true;
                my53.A01.removeCallbacks(my53.A03);
                return null;
            case 20316:
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 == null) {
                    return null;
                }
                Ne2 ne2 = new Ne2(AbstractC44811L6q.A0i(c44871L9k.A00, 0), 0);
                C36687Hba c36687Hba = C36687Hba.A03;
                Context context = c118825ig6.A00;
                C24750yX.A0C(context);
                c36687Hba.A04(context, new C41737Jmi(false, false), ne2, c118825ig6);
                return null;
            case 20318:
                Object objA0210 = c44871L9k.A02(0);
                Object obj4 = c44871L9k.A00.get(1);
                C118825ig c118825igA0A2 = A0A(c36624HaZ, c44871L9k, 2);
                if (obj4 == null) {
                    AbstractC36971HgL.A00(c118825igA0A2, "bk.action.toast.ShowToastV2", "Cannot show toast without options.", null);
                    return null;
                }
                C48966NeD c48966NeD = new C48966NeD(0, c36624HaZ, obj4, objA0210, c118825igA0A2);
                C36687Hba c36687Hba2 = C36687Hba.A03;
                Context context2 = c118825igA0A2.A00;
                C24750yX.A0C(context2);
                c36687Hba2.A04(context2, new C41737Jmi(false, false), c48966NeD, c118825igA0A2);
                return null;
            case 20319:
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 == null) {
                    throw C18N.A0j();
                }
                HTZ htz5 = (HTZ) c44871L9k.A02(0);
                if (htz5.A05 != 16444) {
                    AbstractC36971HgL.A02(AbstractC56223RyW.A00(112), "Signature called with invalid model.");
                    return null;
                }
                C27298CsD c27298CsD = (C27298CsD) AbstractC22353AkE.A0s(htz5, c118825ig7);
                if (!((CX8) c27298CsD.A04.getValue()).A00.isShowing() || ((CX8) c27298CsD.A04.getValue()).A04) {
                    return null;
                }
                C27298CsD.A00(c27298CsD, htz5, false, true);
                return null;
            case 20320:
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 != null) {
                    return A1A(c118825ig8, c44871L9k);
                }
                throw C18N.A0j();
            case 20322:
                Object objA0211 = c44871L9k.A02(0);
                C24750yX.A0K(objA0211, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) objA0211;
                C24750yX.A0G(str2, 0);
                if (!AbstractC40851qU.A01.Bc3()) {
                    return null;
                }
                AbstractC40851qU.A01(str2);
                c36624HaZ.A00++;
                return null;
            case 20324:
                if (c36624HaZ.A00 <= 0) {
                    return null;
                }
                AbstractC40851qU.A00();
                c36624HaZ.A00--;
                return null;
            case 20326:
                Object objA0212 = c44871L9k.A02(0);
                C24750yX.A0K(objA0212, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Number) objA0212).intValue();
                List list = c44871L9k.A00;
                C36537HXq c36537HXq = new C36537HXq(c36624HaZ.A0D, iIntValue, list.size() / 2);
                C09710Mg c09710MgA08 = AbstractC066207a.A08(AbstractC066207a.A09(1, list.size()), 2);
                int i3 = c09710MgA08.A00;
                int i4 = c09710MgA08.A01;
                int i5 = c09710MgA08.A02;
                if (i5 <= 0 ? !(i5 >= 0 || i4 > i3) : i3 <= i4) {
                    while (true) {
                        Object objA0213 = c44871L9k.A02(i3);
                        C24750yX.A0K(objA0213, "null cannot be cast to non-null type kotlin.Int");
                        c36537HXq.A06.put(((Number) objA0213).intValue(), list.get(i3 + 1));
                        if (i3 != i4) {
                            i3 += i5;
                        }
                    }
                }
                c36537HXq.A0K();
                return c36537HXq;
            case 20328:
                int iIntValue2 = ((Number) c44871L9k.A02(0)).intValue();
                List list2 = c44871L9k.A00;
                String str3 = (String) list2.get(1);
                Object obj5 = list2.get(2);
                if (obj5 == null) {
                    C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
                    throw C0RU.createAndThrow();
                }
                Map map = (Map) obj5;
                C24750yX.A0G(map, 2);
                C4D5 c4d5A00 = LDH.A00(str3, iIntValue2);
                if (c4d5A00 == null) {
                    return null;
                }
                LDH.A02(c4d5A00, map);
                return null;
            case 20329:
                LDH.A03(null, (String) c44871L9k.A02(1), (String) c44871L9k.A02(2), (Map) c44871L9k.A02(3), ((Number) c44871L9k.A02(0)).intValue());
                return null;
            case 20330:
                Object objA0214 = c44871L9k.A02(0);
                C24750yX.A0K(objA0214, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue3 = ((Number) objA0214).intValue();
                Object objA0215 = c44871L9k.A02(1);
                C24750yX.A0K(objA0215, "null cannot be cast to non-null type kotlin.String");
                Object objA0216 = c44871L9k.A02(2);
                C24750yX.A0K(objA0216, "null cannot be cast to non-null type kotlin.String");
                Object objA0217 = c44871L9k.A02(3);
                C24750yX.A0K(objA0217, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
                Object obj6 = c44871L9k.A00.get(4);
                C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.Long");
                LDH.A03((Long) obj6, (String) objA0215, (String) objA0216, (Map) objA0217, iIntValue3);
                return null;
            case 20331:
                int iIntValue4 = ((Number) c44871L9k.A02(0)).intValue();
                String str4 = (String) c44871L9k.A02(1);
                String str5 = (String) c44871L9k.A02(2);
                int iIntValue5 = ((Number) c44871L9k.A02(3)).intValue();
                C24750yX.A0G(str5, 2);
                C4D5 c4d5A002 = LDH.A00(str4, iIntValue4);
                if (c4d5A002 == null) {
                    return null;
                }
                c4d5A002.A7P(str5, TimeUnit.SECONDS, iIntValue5);
                return null;
            case 20332:
                Object objA0218 = c44871L9k.A02(0);
                C24750yX.A0K(objA0218, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue6 = ((Number) objA0218).intValue();
                Object objA0219 = c44871L9k.A02(1);
                C24750yX.A0K(objA0219, "null cannot be cast to non-null type kotlin.String");
                Object objA0220 = c44871L9k.A02(2);
                C24750yX.A0K(objA0220, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) objA0220;
                C24750yX.A0G(str6, 2);
                C4D5 c4d5A003 = LDH.A00((String) objA0219, iIntValue6);
                if (c4d5A003 == null) {
                    return null;
                }
                c4d5A003.A7e(str6);
                return null;
            case 20333:
                Object objA0221 = c44871L9k.A02(0);
                C24750yX.A0K(objA0221, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue7 = ((Number) objA0221).intValue();
                Object objA0222 = c44871L9k.A02(1);
                C24750yX.A0K(objA0222, "null cannot be cast to non-null type kotlin.String");
                String str7 = (String) objA0222;
                Object objA0223 = c44871L9k.A02(2);
                C24750yX.A0K(objA0223, "null cannot be cast to non-null type kotlin.String");
                String str8 = (String) objA0223;
                Object objA0224 = c44871L9k.A02(3);
                C24750yX.A0K(objA0224, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Number) objA0224).longValue();
                HTZ htz6 = (HTZ) c44871L9k.A00.get(4);
                long jNow = HY0.A00().A01.A00.now();
                boolean z = htz6 != null ? htz6.getBoolean(35, false) : false;
                C24750yX.A0G(str8, 2);
                C4D5 c4d5A004 = LDH.A00(str7, iIntValue7);
                if (c4d5A004 == null) {
                    return null;
                }
                c4d5A004.AD1(jLongValue, str8, z, jNow);
                return null;
            case 20334:
                Object objA0225 = c44871L9k.A02(0);
                C24750yX.A0K(objA0225, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue8 = ((Number) objA0225).intValue();
                Object objA0226 = c44871L9k.A02(1);
                C24750yX.A0K(objA0226, "null cannot be cast to non-null type kotlin.String");
                Object objA0227 = c44871L9k.A02(2);
                C24750yX.A0K(objA0227, "null cannot be cast to non-null type kotlin.String");
                String str9 = (String) objA0227;
                C24750yX.A0G(str9, 2);
                C4D5 c4d5A005 = LDH.A00((String) objA0226, iIntValue8);
                if (c4d5A005 == null) {
                    return null;
                }
                c4d5A005.DD5(str9);
                return null;
            case 20336:
                Object objA0228 = c44871L9k.A02(0);
                C24750yX.A0K(objA0228, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue9 = ((Number) objA0228).intValue();
                Object objA0229 = c44871L9k.A02(1);
                C24750yX.A0K(objA0229, "null cannot be cast to non-null type kotlin.String");
                String str10 = (String) c44871L9k.A00.get(2);
                C4D5 c4d5A006 = LDH.A00((String) objA0229, iIntValue9);
                if (c4d5A006 == null) {
                    return null;
                }
                c4d5A006.ATA(str10);
                return null;
            case 20339:
                int iIntValue10 = ((Number) c44871L9k.A02(0)).intValue();
                String str11 = (String) c44871L9k.A02(1);
                long jLongValue2 = ((Number) c44871L9k.A02(2)).longValue();
                C44890LAj c44890LAj = (HY0.A0D == null ? HY0.A00() : HY0.A0D).A01;
                if (str11 == null) {
                    return null;
                }
                try {
                    C44890LAj.A00(c44890LAj, iIntValue10, Integer.parseInt(str11), jLongValue2);
                    return null;
                } catch (NumberFormatException e) {
                    AbstractC36971HgL.A03("BloksTTRCFunctionsUtil", e);
                    return null;
                }
            case 20340:
                int iIntValue11 = ((Number) c44871L9k.A02(0)).intValue();
                String str12 = (String) c44871L9k.A00.get(1);
                String str13 = (String) c44871L9k.A02(2);
                C24750yX.A0G(str13, 2);
                C4D5 c4d5A007 = LDH.A00(str12, iIntValue11);
                if (c4d5A007 == null) {
                    return null;
                }
                c4d5A007.BlB(str13, true);
                return null;
            case 20341:
                C4D5 c4d5A008 = LDH.A00((String) c44871L9k.A02(1), ((Number) c44871L9k.A02(0)).intValue());
                if (c4d5A008 == null) {
                    return null;
                }
                c4d5A008.Bdi();
                return null;
            case 20354:
                Object objA0230 = c44871L9k.A02(0);
                C24750yX.A0K(objA0230, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                if (((C22873At5) HYL.A06((HTZ) objA0230, A0A(c36624HaZ, c44871L9k, 1))) == null) {
                    return null;
                }
                Context context3 = HY0.A00().A00;
                C24750yX.A0C(context3);
                if (C2IO.A03()) {
                    return Integer.valueOf((int) AbstractC41124JcZ.A01(context3, r2.A02.A05));
                }
                throw AnonymousClass001.A0T("Cannot getScroll off the main thread!");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:488:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0899  */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean, java.lang.Object, java.net.URI] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1h(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) throws NumberFormatException {
        DisplayMetrics displayMetrics;
        int selectionStart;
        C2BT c2btA00;
        InterfaceC75793dd gkL;
        FbUserSession fbUserSession;
        double dDoubleValue;
        String str;
        String strA0H;
        Dialog dialogA00;
        FragmentActivity fragmentActivityA05;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        InterfaceC44543KyP interfaceC44543KyPA0C;
        InterfaceC44543KyP interfaceC44543KyPAnO2;
        InterfaceC44543KyP interfaceC44543KyPA0A;
        String reason;
        Boolean boolValueOf;
        C36894Hf4 c36894Hf4;
        C36894Hf4 c36894Hf42;
        switch (i) {
            case 20874:
                HTZ htz = (HTZ) c44871L9k.A00.get(0);
                Object objA02 = c44871L9k.A02(1);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue = ((Number) objA02).intValue();
                if (htz != null) {
                    return htz.A06.get(iIntValue);
                }
                return null;
            case 20884:
                List list = c44871L9k.A00;
                String str2 = (String) list.get(1);
                HTZ htz2 = (HTZ) list.get(2);
                if (htz2 != null) {
                    interfaceC44543KyPAnO = htz2.AnO(41);
                    interfaceC44543KyPAnO2 = htz2.AnO(40);
                    interfaceC44543KyPA0C = htz2.A0C();
                    interfaceC44543KyPA0A = htz2.A0A();
                } else {
                    interfaceC44543KyPAnO = null;
                    interfaceC44543KyPA0C = null;
                    interfaceC44543KyPAnO2 = null;
                    interfaceC44543KyPA0A = null;
                }
                if (str2 != null) {
                    C118825ig c118825ig = c36624HaZ.A03;
                    c118825ig.getClass();
                    C48006Mrx c48006Mrx = (C48006Mrx) AbstractC272018e.A05(132474);
                    Context context = c118825ig.A00;
                    try {
                        C44899LBa c44899LBa = C44899LBa.A01;
                        URI uri = new URI(str2);
                        String strA01 = C44899LBa.A01(new C48967NeE(uri), true);
                        ?? uri2 = uri;
                        if (strA01 != null) {
                            uri2 = new URI(strA01);
                        }
                        boolean zA1X = C18N.A1X(AbstractC44812L6r.A0e(AbstractC93734aB.A0b()), 36322774645493105L);
                        String path = (uri2.getScheme() == null || !uri2.getScheme().equals("content")) ? uri2.toURL().getPath() : C0CP.A01(context.getContentResolver(), C0C4.A04(uri2.toString()));
                        if (!zA1X || path == null) {
                            ((Executor) c48006Mrx.A01.get()).execute(new RunnableC50184OFs(c48006Mrx, c36624HaZ, interfaceC44543KyPA0C, interfaceC44543KyPAnO2, interfaceC44543KyPA0A, interfaceC44543KyPAnO, path));
                        } else {
                            try {
                                try {
                                    AbstractC44812L6r.A1F(context);
                                    C0MD c0md = new C0MD();
                                    c0md.A0H(path);
                                    c0md.A0D(AbstractC93754aD.A0K());
                                    c0md.A0C(context, "image/", "video/", "audio/", "application/pdf");
                                    c0md.A0A();
                                    C46433M0t c46433M0t = new C46433M0t(((FBCask) C272118f.A01(131131)).A01(AbstractC44953LDy.A00(c36624HaZ), 1629850392).getCanonicalPath());
                                    if (path.toLowerCase(Locale.US).startsWith("file://")) {
                                        try {
                                            C0MD c0md2 = new C0MD();
                                            c0md2.A0G(c46433M0t, new URI(path));
                                            c0md2.A0A();
                                        } catch (URISyntaxException unused) {
                                            boolValueOf = true;
                                        }
                                    } else {
                                        C0MD c0md3 = new C0MD();
                                        c0md3.A0F(c46433M0t, path, false);
                                        c0md3.A0A();
                                    }
                                    boolValueOf = true;
                                } catch (SecurityException unused2) {
                                    boolValueOf = Boolean.valueOf((boolean) uri2);
                                }
                                if (boolValueOf.booleanValue()) {
                                    throw new SecurityException("Sensitive e2ee file path detected");
                                }
                                ((Executor) c48006Mrx.A01.get()).execute(new RunnableC50184OFs(c48006Mrx, c36624HaZ, interfaceC44543KyPA0C, interfaceC44543KyPAnO2, interfaceC44543KyPA0A, interfaceC44543KyPAnO, path));
                            } catch (IOException e) {
                                if (interfaceC44543KyPA0C != null) {
                                    AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA0C, e.getMessage());
                                    return null;
                                }
                            }
                        }
                    } catch (MalformedURLException e2) {
                        if (interfaceC44543KyPA0C != null) {
                            reason = e2.getMessage();
                            AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA0C, reason);
                            return null;
                        }
                    } catch (URISyntaxException e3) {
                        if (interfaceC44543KyPA0C != null) {
                            reason = e3.getReason();
                            AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA0C, reason);
                            return null;
                        }
                    }
                }
                return null;
            case 20934:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                List list2 = c44871L9k.A00;
                String str3 = (String) list2.get(0);
                String str4 = (String) list2.get(1);
                String str5 = (String) list2.get(2);
                Map map = (Map) list2.get(3);
                Object objA022 = c44871L9k.A02(4);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                List list3 = (List) objA022;
                InterfaceC44543KyP interfaceC44543KyPA01 = LDQ.A01(list2.get(5));
                InterfaceC44543KyP interfaceC44543KyPA012 = LDQ.A01(list2.get(6));
                if (abstractC36523HXaA01 instanceof LD7) {
                    fragmentActivityA05 = A05(abstractC36523HXaA01);
                    C24750yX.A0K(fragmentActivityA05, "null cannot be cast to non-null type com.facebook.bloks.messenger.activity.MSGBloksActivity");
                } else {
                    fragmentActivityA05 = null;
                }
                if (str3 != null && str3.length() != 0 && str5 != null && str5.length() != 0 && str4 != null && str4.length() != 0 && fragmentActivityA05 != null) {
                    Object objA0S = (map == null || !map.containsKey("payload")) ? AnonymousClass001.A0S() : map.get("payload");
                    if (!(!list3.isEmpty())) {
                        throw new IllegalArgumentException();
                    }
                    MPX mpxA01 = N6W.A01(str5, str3, str4, list3);
                    N3L n3lA09 = C95914eP.A09();
                    MediatorLiveData mediatorLiveDataA02 = new NNO(NNO.A07, null, fragmentActivityA05, n3lA09, n3lA09.A0A).A02(mpxA01, objA0S, C18N.A0w(list3, 0));
                    mediatorLiveDataA02.observe(fragmentActivityA05, new C48897Nct((LiveData) mediatorLiveDataA02, (Observer) new C48884Ncg(1, interfaceC44543KyPA01, interfaceC44543KyPA012, c36624HaZ), 18));
                    return null;
                }
                return null;
            case 22044:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA012 instanceof LD7) {
                    AbstractC272018e.A05(82597);
                    C273418w c273418wA00 = C273318u.A00(115547);
                    InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 0);
                    InterfaceC44543KyP interfaceC44543KyPA0K = A0K(c44871L9k.A00, 1);
                    CropImageParams cropImageParams = new CropImageParams();
                    C5VO c5vo = C5VO.A0G;
                    new SingletonImmutableSet(c5vo);
                    C27694D0d.A00(((LD7) abstractC36523HXaA012).A02, new C49603NrI(c273418wA00, c36624HaZ, interfaceC44543KyPA00, interfaceC44543KyPA0K, 0), new PickMediaDialogParams(cropImageParams, FKM.A02, null, C18N.A13(c5vo), false));
                    return null;
                }
                return null;
            case 22046:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA013 instanceof LD7) {
                    AbstractC272018e.A05(82597);
                    C273418w c273418wA01 = C273318u.A01(abstractC36523HXaA013.A00, 115547);
                    InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 0);
                    InterfaceC44543KyP interfaceC44543KyPA0K2 = A0K(c44871L9k.A00, 1);
                    FKM fkm = FKM.A03;
                    CropImageParams cropImageParams2 = new CropImageParams();
                    C5VO c5vo2 = C5VO.A0G;
                    new SingletonImmutableSet(c5vo2);
                    C27694D0d.A00(((LD7) abstractC36523HXaA013).A02, new C49603NrI(c273418wA01, c36624HaZ, interfaceC44543KyPA002, interfaceC44543KyPA0K2, 1), new PickMediaDialogParams(cropImageParams2, fkm, null, C18N.A13(c5vo2), false));
                    return null;
                }
                return null;
            case 22048:
                AbstractC36523HXa abstractC36523HXaA014 = AbstractC44953LDy.A01(c36624HaZ);
                boolean z = true;
                List list4 = c44871L9k.A00;
                String str6 = (String) list4.get(1);
                String str7 = (String) list4.get(0);
                Intent intent = new Intent("com.facebook.orca.notify.SECURE_VIEW", C0C4.A04("fb-messenger://share"));
                if (str6 != null) {
                    boolean z2 = str6.length() == 0;
                    if (str7 != null && str7.length() != 0) {
                        z = false;
                    }
                    if (z ^ z2) {
                        if (str6 == null || str6.length() == 0) {
                            intent.putExtra("ShareType", AbstractC76793hO.A00(54));
                            intent.putExtra(AbstractC76793hO.A00(219), str7);
                        } else {
                            intent.putExtra("ShareType", ECE.A00(126));
                            intent.putExtra(ECE.A00(205), str6);
                        }
                        AbstractC10200Or.A09(abstractC36523HXaA014.A00, intent);
                        return null;
                    }
                }
                return null;
            case 22052:
                AbstractC36523HXa abstractC36523HXaA015 = AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA002 = C273318u.A00(100131);
                List<HTZ> list5 = (List) c44871L9k.A00.get(0);
                if (!list5.isEmpty()) {
                    C0M4 c0m4 = c273418wA002.A00;
                    c0m4.get();
                    Context context2 = abstractC36523HXaA015.A00;
                    c0m4.get();
                    FFv fFvA01 = C34395GLy.A01(context2);
                    for (HTZ htz3 : list5) {
                        fFvA01.add(A2M(htz3, "")).A04 = new MenuItemOnMenuItemClickListenerC42178Jyx(c36624HaZ, htz3, 0);
                    }
                    ((C37903Hzt) fFvA01).A01 = 1;
                    dialogA00 = C34395GLy.A00(context2, fFvA01);
                    dialogA00.show();
                    return null;
                }
                return null;
            case 22053:
                AbstractC36523HXa abstractC36523HXaA016 = AbstractC44953LDy.A01(c36624HaZ);
                C93784aG c93784aG = (C93784aG) AbstractC272018e.A05(68401);
                List list6 = c44871L9k.A00;
                String str8 = (String) list6.get(0);
                String str9 = (String) list6.get(1);
                List list7 = (List) list6.get(2);
                C23061AwO c23061AwOA04 = c93784aG.A04(abstractC36523HXaA016.A00);
                c23061AwOA04.A0P(str8);
                c23061AwOA04.A0J(str9);
                if (list7 != null) {
                    return A0b(c23061AwOA04, c36624HaZ, c44871L9k, list7);
                }
                dialogA00 = c23061AwOA04.A0L();
                dialogA00.show();
                return null;
            case 22055:
                AbstractC36523HXa abstractC36523HXaA017 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA017 instanceof LD7) {
                    return A0m(abstractC36523HXaA017, c44871L9k, c36624HaZ);
                }
                return null;
            case 22056:
                if (AbstractC44953LDy.A01(c36624HaZ) instanceof LD7) {
                    return A1L(c36624HaZ, c44871L9k);
                }
                return null;
            case 22090:
                AbstractC36523HXa abstractC36523HXaA018 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA018 instanceof LD7) {
                    Context context3 = abstractC36523HXaA018.A00;
                    ViewerContext viewerContext = (ViewerContext) C273318u.A05(context3, 66264);
                    long j = Long.parseLong(c44871L9k.A00().toString());
                    ((C5Rw) C273318u.A05(context3, 99300)).A02(ThreadKey.A0N(j, AbstractC93734aB.A09(viewerContext.mUserId))).A03(new C35075Gk7(context3, AbstractC44953LDy.A00(c36624HaZ), abstractC36523HXaA018, C273318u.A01(context3, 66826), j));
                    return null;
                }
                return null;
            case 22094:
                AbstractC36523HXa abstractC36523HXaA019 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA019 instanceof LD7) {
                    return A0n(abstractC36523HXaA019, c44871L9k, c36624HaZ);
                }
                return null;
            case 22097:
                AbstractC36523HXa abstractC36523HXaA0110 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA0110 instanceof LD7) {
                    C0X0 c0x0 = ((LD7) abstractC36523HXaA0110).A02;
                    Object objA00 = c44871L9k.A00();
                    C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.Number");
                    long jA07 = AnonymousClass001.A07(objA00);
                    MuteCommunityNotificationDialogFragment.A0A.A00(c0x0, new C49570Nql(c36624HaZ, A0J(c44871L9k)), ThreadKey.A09(jA07), jA07);
                    return null;
                }
                return null;
            case 22099:
                AbstractC36523HXa abstractC36523HXaA0111 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA0111 instanceof LD7) {
                    return A0j(abstractC36523HXaA0111, c36624HaZ, c44871L9k);
                }
                return null;
            case 22109:
                C273418w c273418wA003 = C273518x.A00(132468);
                HTZ htz4 = (HTZ) c44871L9k.A00.get(0);
                if (htz4 != null && (strA0H = htz4.A0H()) != null) {
                    AbstractC36523HXa abstractC36523HXaA0112 = AbstractC44953LDy.A01(c36624HaZ);
                    C47897Mq7 c47897Mq7 = (C47897Mq7) C273418w.A0D(c273418wA003);
                    Context context4 = abstractC36523HXaA0112.A00;
                    if (c47897Mq7.A00 != null) {
                        C1BN.A03();
                        C34820Gfu c34820Gfu = c47897Mq7.A00;
                        if (c34820Gfu != null) {
                            c34820Gfu.DDQ();
                        }
                        c47897Mq7.A00 = null;
                    }
                    C34820Gfu c34820GfuA03 = ((GDQ) C273418w.A0D(c47897Mq7.A01)).A03(context4, strA0H);
                    c34820GfuA03.ABM();
                    c47897Mq7.A00 = c34820GfuA03;
                    return null;
                }
                return null;
            case 22249:
                AbstractC36523HXa abstractC36523HXaA0113 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA0113 instanceof LD7) {
                    List listA11 = AbstractC22353AkE.A11(((LD7) abstractC36523HXaA0113).A02);
                    C24750yX.A0C(listA11);
                    Fragment fragment = (Fragment) listA11.get(AnonymousClass001.A05(listA11));
                    if (fragment instanceof C09Z) {
                        ((C09Z) fragment).A0z();
                        return null;
                    }
                }
                return null;
            case 22345:
                AbstractC36523HXa abstractC36523HXaA0114 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA0114 instanceof LD7) {
                    C07L c07l = ((LD7) abstractC36523HXaA0114).A02.A0U;
                    int iA05 = AnonymousClass001.A05(c07l.A0B());
                    List listA0B = c07l.A0B();
                    C24750yX.A0C(listA0B);
                    while (true) {
                        if (iA05 >= 0) {
                            Fragment fragment2 = (Fragment) listA0B.get(iA05);
                            if (fragment2 instanceof LDW) {
                                LDW ldw = (LDW) fragment2;
                                if (ldw != null) {
                                    Object objA0e = AbstractC44810L6p.A0e(c44871L9k, 0);
                                    if (objA0e == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    ldw.A1X(A0A(c36624HaZ, c44871L9k, 1), (HTZ) objA0e);
                                    return null;
                                }
                            } else {
                                iA05--;
                            }
                        }
                    }
                }
                return null;
            case 22376:
                TreeJNI treeJNI = (TreeJNI) c44871L9k.A00.get(0);
                if (treeJNI != null) {
                    Object objA01 = c44871L9k.A01();
                    AbstractC44810L6p.A1J(objA01);
                    if (treeJNI.getField_UNTYPED((String) objA01) == null) {
                        return null;
                    }
                    return treeJNI;
                }
                return null;
            case 22377:
                List list8 = c44871L9k.A00;
                TreeJNI treeJNI2 = (TreeJNI) list8.get(0);
                int size = list8.size() - 2;
                if (1 <= size) {
                    int i2 = 1;
                    while (treeJNI2 != null) {
                        treeJNI2 = (TreeJNI) treeJNI2.getField_UNTYPED(A2O(c44871L9k, i2));
                        if (i2 != size) {
                            i2++;
                        } else if (treeJNI2 != null) {
                            return treeJNI2.getField_UNTYPED(A2O(c44871L9k, list8.size() - 1));
                        }
                    }
                } else if (treeJNI2 != null) {
                }
                return null;
            case 22378:
                List list9 = c44871L9k.A00;
                TreeJNI treeJNI3 = (TreeJNI) list9.get(0);
                if (treeJNI3 != null) {
                    return A0p(treeJNI3, c44871L9k, list9);
                }
                throw AbstractC10760Rg.A06("BKPandoRequire: Got unexpected null at field ", AnonymousClass001.A0k().toString());
            case 22545:
                C1D3 c1d3 = (C1D3) AbstractC47542Mk8.A00.getValue();
                return c1d3 != null ? c1d3.A01() : "en_US";
            case 22628:
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz5 = (HTZ) objA023;
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null || (c36894Hf42 = (C36894Hf4) HYL.A06(htz5, c118825ig2)) == null) {
                    return null;
                }
                C2IO.A02(null);
                TextInputView textInputView = c36894Hf42.A02;
                selectionStart = textInputView != null ? textInputView.getSelectionEnd() : -1;
                return Integer.valueOf(selectionStart);
            case 22629:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz6 = (HTZ) objA024;
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 == null || (c36894Hf4 = (C36894Hf4) HYL.A06(htz6, c118825ig3)) == null) {
                    return null;
                }
                C2IO.A02(null);
                TextInputView textInputView2 = c36894Hf4.A02;
                if (textInputView2 != null) {
                    selectionStart = textInputView2.getSelectionStart();
                }
                return Integer.valueOf(selectionStart);
            case 22654:
                Resources resources = HY0.A00().A00.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    selectionStart = displayMetrics.densityDpi;
                    return Integer.valueOf(selectionStart);
                }
                return null;
            case 22664:
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 != null) {
                    return A0r(c118825ig4);
                }
                return null;
            case 22743:
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 != null) {
                    return A16(c118825ig5, c44871L9k);
                }
                return null;
            case 22788:
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 != null) {
                    return A18(c118825ig6, c44871L9k);
                }
                throw AnonymousClass001.A0O();
            case 22823:
                Object objA025 = c44871L9k.A02(0);
                if (objA025 instanceof C36871Heg) {
                    objA025 = ((C36871Heg) objA025).A00(c36624HaZ, C44871L9k.A01);
                }
                if (objA025 instanceof Animator) {
                    return objA025;
                }
                return null;
            case 23049:
                Object objA026 = c44871L9k.A02(0);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue = ((Number) objA026).longValue();
                Object objA012 = c44871L9k.A01();
                C24750yX.A0K(objA012, "null cannot be cast to non-null type kotlin.String");
                Object objA027 = c44871L9k.A02(2);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue2 = ((Number) objA027).longValue();
                Object objA028 = c44871L9k.A02(3);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.String");
                String str10 = (String) objA028;
                Object objA029 = c44871L9k.A02(4);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue3 = ((Number) objA029).longValue();
                Object objA0210 = c44871L9k.A02(5);
                C24750yX.A0K(objA0210, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue4 = ((Number) objA0210).longValue();
                Object objA0211 = c44871L9k.A02(6);
                C24750yX.A0K(objA0211, "null cannot be cast to non-null type kotlin.String");
                String str11 = (String) objA0211;
                String str12 = (String) c44871L9k.A00.get(7);
                Object objA0212 = c44871L9k.A02(8);
                C24750yX.A0K(objA0212, "null cannot be cast to non-null type kotlin.String");
                String str13 = (String) objA0212;
                C46264LvG c46264LvG = new C46264LvG((C4GJ) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 16585));
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46264LvG.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new C59092Ti5(mailboxFutureImpl, c46264LvG, str10, str11, str12, str13, (String) objA012, jLongValue, jLongValue2, jLongValue3, jLongValue4))) {
                    mailboxFutureImpl.cancel(false);
                    return null;
                }
                return null;
            case 23123:
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 != null) {
                    return A17(c118825ig7, c44871L9k);
                }
                throw AnonymousClass001.A0O();
            case 23277:
                List listUnmodifiableList = Collections.unmodifiableList(c44871L9k.A00);
                C24750yX.A0C(listUnmodifiableList);
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listUnmodifiableList, 10));
                for (Object obj : listUnmodifiableList) {
                    str = "null cannot be cast to non-null type kotlin.Number";
                    if (obj == null) {
                        C24750yX.A0K(obj, str);
                        throw C0RU.createAndThrow();
                    }
                    arrayList.add(Double.valueOf(((Number) obj).doubleValue()));
                }
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    throw AnonymousClass001.A14();
                }
                dDoubleValue = ((Number) it.next()).doubleValue();
                while (it.hasNext()) {
                    dDoubleValue = Math.max(dDoubleValue, ((Number) it.next()).doubleValue());
                }
                return AbstractC36807Hdb.A00(dDoubleValue);
            case 23278:
                List listUnmodifiableList2 = Collections.unmodifiableList(c44871L9k.A00);
                C24750yX.A0C(listUnmodifiableList2);
                ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(listUnmodifiableList2, 10));
                for (Object obj2 : listUnmodifiableList2) {
                    str = "null cannot be cast to non-null type kotlin.Number";
                    if (obj2 == null) {
                        C24750yX.A0K(obj2, str);
                        throw C0RU.createAndThrow();
                    }
                    arrayList2.add(Double.valueOf(((Number) obj2).doubleValue()));
                }
                Iterator it2 = arrayList2.iterator();
                if (!it2.hasNext()) {
                    throw AnonymousClass001.A14();
                }
                dDoubleValue = ((Number) it2.next()).doubleValue();
                while (it2.hasNext()) {
                    dDoubleValue = Math.min(dDoubleValue, ((Number) it2.next()).doubleValue());
                }
                return AbstractC36807Hdb.A00(dDoubleValue);
            case 23484:
                AbstractC36523HXa abstractC36523HXaA0115 = AbstractC44953LDy.A01(c36624HaZ);
                NudityProtectionUpsellNuxFragment nudityProtectionUpsellNuxFragment = new NudityProtectionUpsellNuxFragment();
                C25709C6g c25709C6g = new C25709C6g();
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 != null && (fbUserSession = (FbUserSession) c118825ig8.A00(R.id._name_removed__res_0x7f0b026b)) != null) {
                    C165727oc c165727oc = new C165727oc(fbUserSession);
                    if (abstractC36523HXaA0115 instanceof LD7) {
                        LD7 ld7 = (LD7) abstractC36523HXaA0115;
                        C0X0 c0x02 = ld7.A02;
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(ld7.A01.mView);
                        if (!c165727oc.A01.A00(EnumC165757of.A02)) {
                            nudityProtectionUpsellNuxFragment.A0x(c0x02, "nudity_protection_upsell_nux_fragment");
                            return null;
                        }
                        if (interfaceC875145mA00.Baj()) {
                            interfaceC875145mA00.DA6(c25709C6g, C0RG.A01, AbstractC22351AkC.A00(655));
                            return null;
                        }
                    }
                }
                return null;
            case 23533:
                Object objA0213 = c44871L9k.A02(0);
                C24750yX.A0K(objA0213, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue5 = ((Number) objA0213).longValue();
                AbstractC36841HeB.A01(c44871L9k.A02(1));
                InterfaceC44543KyP interfaceC44543KyPA013 = LDQ.A01(c44871L9k.A00.get(2));
                AbstractC36523HXa abstractC36523HXaA0116 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA0116 instanceof LD7) {
                    Context context5 = abstractC36523HXaA0116.A00;
                    FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
                    c2btA00 = ((C2BR) C273318u.A05(context5, 66826)).A00(context5, fbUserSessionA00, AbstractC93744aC.A0P(jLongValue5));
                    gkL = new GkL(0, context5, fbUserSessionA00, abstractC36523HXaA0116, c36624HaZ, interfaceC44543KyPA013);
                    c2btA00.A02(gkL);
                    return null;
                }
                return null;
            case 23622:
                Object objA0214 = c44871L9k.A02(0);
                C24750yX.A0K(objA0214, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue6 = ((Number) objA0214).longValue();
                AbstractC36841HeB.A01(c44871L9k.A02(1));
                InterfaceC44543KyP interfaceC44543KyPA014 = LDQ.A01(c44871L9k.A00.get(2));
                AbstractC36523HXa abstractC36523HXaA0117 = AbstractC44953LDy.A01(c36624HaZ);
                C03G c03g = new C03G();
                if (abstractC36523HXaA0117 instanceof LD7) {
                    c03g.element = AbstractC44921yC.A00(((LD7) abstractC36523HXaA0117).A01.mView);
                    Context context6 = abstractC36523HXaA0117.A00;
                    FbUserSession fbUserSessionA002 = AbstractC44953LDy.A00(c36624HaZ);
                    c2btA00 = ((C2BR) C273318u.A05(context6, 66826)).A00(context6, fbUserSessionA002, AbstractC93744aC.A0P(jLongValue6));
                    gkL = new C35089GkP(0, context6, fbUserSessionA002, abstractC36523HXaA0117, c36624HaZ, interfaceC44543KyPA014, c03g);
                    c2btA00.A02(gkL);
                    return null;
                }
                return null;
            default:
                return A1i(c36624HaZ, c44871L9k, i);
        }
    }

    public static Object A1i(final C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        String str;
        String str2;
        AnonymousClass473 anonymousClass473A02;
        Context context;
        Intent intentA03;
        switch (i) {
            case 20772:
                List list = c44871L9k.A00;
                String str3 = (String) list.get(0);
                C24750yX.A0K(c44871L9k.A02(1), "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                String str4 = (String) list.get(2);
                C24750yX.A0C(((LDQ) c44871L9k.A02(3)).A00);
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig == null || (context = c118825ig.A00) == null) {
                    throw AnonymousClass001.A0O();
                }
                intentA03 = AbstractC76803hP.A03();
                intentA03.putExtra("initial_url", str3);
                intentA03.putExtra("terminal_url", str4);
                intentA03.setClass(context, MsplitContactExportWebviewLauncher.class);
                intentA03.setFlags(268435456);
                AbstractC10200Or.A09(context, intentA03);
                return null;
            case 20872:
                String str5 = (String) c44871L9k.A00.get(0);
                MIA miaA00 = NKW.A00(str5);
                C24750yX.A0K(miaA00, "null cannot be cast to non-null type com.facebook.common.payments.paymentmethods.creditcardvalidations.PaymentCardType");
                HashMap map = new HashMap();
                map.put("cardType", miaA00.typeName);
                boolean z = false;
                if (str5 != null && str5.length() != 0) {
                    String strA15 = AbstractC44812L6r.A15(str5, "[^\\d+]");
                    MIA miaA002 = NKW.A00(str5);
                    if (miaA002 != MIA.A07 && strA15.length() == miaA002.cardLength) {
                        int iA02 = AbstractC44810L6p.A02(strA15, 0);
                        int iA03 = 0;
                        for (int i2 = 0; i2 < iA02; i2++) {
                            iA03 += AbstractC44815L6u.A03(iA02, i2, strA15);
                        }
                        if (iA03 % 10 == 0) {
                            z = true;
                        }
                    }
                }
                map.put("isValid", Boolean.valueOf(z));
                return map;
            case 20875:
                C19p c19p = (C19p) C272118f.A01(66011);
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null || (anonymousClass473A02 = (AnonymousClass473) c118825ig2.A00(R.id._name_removed__res_0x7f0b026b)) == null) {
                    anonymousClass473A02 = c19p.A02();
                }
                return Boolean.valueOf(((C33151bO) AbstractC29061Hl.A06(anonymousClass473A02, 68393)).A00());
            case 20926:
                C118825ig c118825ig3 = c36624HaZ.A03;
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) objA01;
                Object objA02 = c44871L9k.A02(2);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
                String str7 = (String) objA02;
                Object objA022 = c44871L9k.A02(3);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                String str8 = (String) objA022;
                Object objA023 = c44871L9k.A02(4);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                List list2 = (List) objA023;
                Object objA024 = c44871L9k.A02(5);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                Map map2 = (Map) objA024;
                Object objA025 = c44871L9k.A02(6);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                List list3 = (List) objA025;
                Object objA026 = c44871L9k.A02(7);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.String");
                String str9 = (String) objA026;
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(8)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) c44871L9k.A02(9)).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                Object objA027 = c44871L9k.A02(10);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.Boolean");
                Boolean bool = (Boolean) objA027;
                if (str8 != null) {
                    return A2J(str9, list3, map2, list2, str7, str6, bool, str8, interfaceC44543KyP2, interfaceC44543KyP, c36624HaZ, c118825ig3);
                }
                C24750yX.A0F(c118825ig3);
                AbstractC48712NMi.A02(c118825ig3.A00, new C49857O1j(c36624HaZ, interfaceC44543KyP, interfaceC44543KyP2, 1), bool, str6, str8, str7, str9, list2, list3, map2);
                throw C0RU.createAndThrow();
            case 22045:
                InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A00()).A00;
                C24750yX.A0C(interfaceC44543KyP3);
                List list4 = c44871L9k.A00;
                HTZ htz = (HTZ) list4.get(1);
                Object obj = list4.get(3);
                C24750yX.A0C(obj);
                C118825ig c118825ig4 = (C118825ig) obj;
                Context context2 = c118825ig4.A00;
                C24750yX.A0C(context2);
                return A2H(c36624HaZ, list4, htz != null ? htz.getLong(35, 0L) : 0L, context2, c118825ig4, interfaceC44543KyP3);
            case 22095:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                Object objA028 = c44871L9k.A02(0);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue = ((Number) objA028).longValue();
                InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                Context context3 = abstractC36523HXaA01.A00;
                FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
                ((C30392ELa) AbstractC29061Hl.A06(fbUserSessionA00, 100309)).A02(null, jLongValue).A01(new C49572Nqn(context3, fbUserSessionA00, new ED7(40, interfaceC44543KyP4, c36624HaZ)));
                return null;
            case 22096:
                return A1Y(c36624HaZ, c44871L9k);
            case 22100:
                Context context4 = AbstractC44953LDy.A01(c36624HaZ).A00;
                String strValueOf = String.valueOf(c44871L9k.A00.get(0));
                C140926iV c140926iV = (C140926iV) C272118f.A01(100027);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context4, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                Uri uriA04 = C0C4.A04(strValueOf);
                C24750yX.A0C(uriA04);
                c140926iV.A0M(context4, uriA04, fbUserSessionA06, "MSGBloksIXTOpenUrlImplementation.evaluate");
                return null;
            case 22108:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                C47897Mq7 c47897Mq7 = (C47897Mq7) C272118f.A01(132468);
                Object obj2 = c44871L9k.A00.get(1);
                long jA07 = obj2 instanceof Number ? AnonymousClass001.A07(obj2) * 1000 : 0L;
                if (c47897Mq7.A00 != null) {
                    FbUserSession fbUserSessionA03 = C1BN.A03();
                    if (jA07 > 0) {
                        AnonymousClass001.A09().postDelayed(new OAB(fbUserSessionA03, c47897Mq7), jA07);
                    } else {
                        C34820Gfu c34820Gfu = c47897Mq7.A00;
                        if (c34820Gfu != null) {
                            c34820Gfu.DDQ();
                        }
                        c47897Mq7.A00 = null;
                    }
                }
                abstractC36523HXaA012.A01().A01(ECE.A00(75));
                return null;
            case 22237:
                C118825ig c118825ig5 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig5, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                context = ((AbstractC36523HXa) c118825ig5.A02).A00;
                C273418w c273418wA01 = C273318u.A01(context, 100176);
                C34640Gcq c34640Gcq = (C34640Gcq) C273318u.A05(context, 100180);
                String str10 = (String) c44871L9k.A00.get(0);
                InterfaceC44543KyP interfaceC44543KyP5 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP5);
                InterfaceC44543KyP interfaceC44543KyP6 = ((LDQ) c44871L9k.A02(2)).A00;
                C24750yX.A0C(interfaceC44543KyP6);
                C24750yX.A0F(str10);
                Locale locale = Locale.US;
                C24750yX.A0D(locale);
                String upperCase = str10.toUpperCase(locale);
                C24750yX.A0C(upperCase);
                Integer numA00 = AbstractC28071Cf.A00(upperCase);
                Integer numA002 = c34640Gcq.A00();
                FKO fko = C0RG.A0Y != numA00 ? FKO.A03 : FKO.A02;
                intentA03 = C18N.A0E(context, MontageAudiencePickerActivity.class);
                intentA03.putExtra("mode", fko);
                if (numA002 != null && numA002 == numA00) {
                    FRV.A01 = true;
                    FRV.A00 = new C34070G3g(c273418wA01, c36624HaZ, interfaceC44543KyP5, interfaceC44543KyP6, numA00);
                }
                AbstractC10200Or.A09(context, intentA03);
                return null;
            case 22241:
                final C118825ig c118825ig6 = c36624HaZ.A03;
                c118825ig6.getClass();
                List list5 = c44871L9k.A00;
                final HTZ htz2 = (HTZ) list5.get(0);
                C06D.A02(htz2);
                final HashMap mapA02 = LDT.A02((HashMap) list5.get(1));
                HTZ htzB0l = htz2.B0l(41);
                final int i3 = htzB0l != null ? htzB0l.getInt(45, 719983200) : 719983200;
                InterfaceC44628Kzm interfaceC44628Kzm = new InterfaceC44628Kzm() { // from class: X.Ne5
                    @Override // p000X.InterfaceC44628Kzm
                    public final void ASV(Context context5, C118825ig c118825ig7, Integer num) {
                        C118825ig c118825ig8 = c118825ig6;
                        Map mapA0w = mapA02;
                        HTZ htz3 = htz2;
                        C36624HaZ c36624HaZ2 = c36624HaZ;
                        int i4 = i3;
                        AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) (c118825ig7 != null ? c118825ig7.A02 : c118825ig8.A02);
                        if (abstractC36523HXa instanceof LD7) {
                            LD7 ld7 = (LD7) abstractC36523HXa;
                            HashMap mapA0w2 = mapA0w == null ? AnonymousClass001.A0w() : new HashMap(mapA0w);
                            String strA11 = AbstractC22357AkI.A11(htz3, "", 35);
                            C48198Mvn c48198Mvn = new C48198Mvn();
                            c48198Mvn.A05 = htz3;
                            HTZ htzB0l2 = htz3.B0l(36);
                            if (htzB0l2 != null) {
                                c48198Mvn.A04 = HYD.A00(c36624HaZ2, htzB0l2);
                            }
                            C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
                            Bundle bundleA0G = C18N.A0G();
                            N4M.A01(bundleA0G, c49946O5f);
                            LGO lgo = new LGO(null, null, null, null, null, strA11, null, null, mapA0w2, AnonymousClass001.A0t(), null, null, null, -1, i4, -1L, -1L, false, false);
                            AbstractC48679NHa.A00(context5, strA11, null, mapA0w2);
                            LGO.A04(bundleA0G, lgo);
                            LDW ldwA00 = AbstractC47010Mad.A00(bundleA0G, 100, false);
                            HTZ htzB0l3 = htz3.B0l(41);
                            String string = htzB0l3 != null ? htzB0l3.getString(36) : null;
                            InterfaceC875145m interfaceC875145mA02 = ld7.A02();
                            if (interfaceC875145mA02 != null) {
                                if (string == null) {
                                    string = LDW.__redex_internal_original_name;
                                }
                                interfaceC875145mA02.DA6(ldwA00, C0RG.A0Y, string);
                                return;
                            }
                        }
                        String strA112 = AbstractC22357AkI.A11(htz3, "", 35);
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        if (mapA0w == null) {
                            mapA0w = AnonymousClass001.A0w();
                        }
                        ((C44827L7j) AbstractC272018e.A05(131714)).A0B(context5, new C46106LqV(null, htz3, strA112, null, mapA0w, linkedHashMapA10, i4, false));
                    }
                };
                C36687Hba c36687Hba = C36687Hba.A03;
                Context context5 = c118825ig6.A00;
                C24750yX.A0G(context5, 1);
                c36687Hba.A04(context5, new C41737Jmi(false, true), interfaceC44628Kzm, c118825ig6);
                return null;
            case 22245:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                C140926iV c140926iV2 = (C140926iV) C272118f.A01(100027);
                String str11 = (String) c44871L9k.A00.get(0);
                Context context6 = abstractC36523HXaA013.A00;
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) C273318u.A05(context6, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy2);
                Uri uriA042 = C0C4.A04(str11);
                C24750yX.A0C(uriA042);
                c140926iV2.A0M(context6, uriA042, fbUserSessionA062, "MSGBloksOpenURLImplementation.evaluate");
                return null;
            case 22341:
                C118825ig c118825ig7 = c36624HaZ.A03;
                c118825ig7.getClass();
                InterfaceC44480KxM interfaceC44480KxM = c118825ig7.A02;
                C24750yX.A0K(interfaceC44480KxM, "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.host.MSGBloksFragmentHost");
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) interfaceC44480KxM;
                String strA00 = AbstractC76793hO.A00(AbstractC36841HeB.A01(c44871L9k.A00.get(0)) ? 29 : 65);
                C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                Context context7 = abstractC36523HXa.A00;
                JU8 ju8 = new JU8();
                ju8.A04 = strA00;
                ju8.A07 = "avatar_editor";
                c41961JsW.A03(context7, new JYF(ju8));
                return null;
            case 22540:
                Object objA029 = c44871L9k.A02(1);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.String");
                String str12 = (String) objA029;
                D4F d4f = AbstractC26633Cgy.A00;
                MediaPlayer mediaPlayer = d4f.A00;
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                }
                C24750yX.A0G(str12, 0);
                MediaPlayer mediaPlayer2 = d4f.A00;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.stop();
                }
                d4f.A01(str12, OO7.A00);
                return null;
            case 22638:
                return A1T(c36624HaZ, c44871L9k);
            case 22662:
                return A1R(c36624HaZ, c44871L9k);
            case 22670:
                boolean z2 = false;
                try {
                    ContentResolver contentResolver = HY0.A00().A00.getContentResolver();
                    int i4 = Settings.Secure.getInt(contentResolver, "accessibility_display_daltonizer_enabled", 0);
                    int i5 = Settings.Secure.getInt(contentResolver, "accessibility_display_daltonizer", -1);
                    if (i4 == 1 && i5 == 0) {
                        z2 = true;
                    }
                } catch (Settings.SettingNotFoundException unused) {
                }
                return Boolean.valueOf(z2);
            case 23044:
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 != null) {
                    C36687Hba.A00();
                    C36687Hba.A02(c118825ig8);
                    return null;
                }
                str = "BKBloksActionScreenEnableChainedNavigationImpl";
                str2 = "Chained navigation can only be enabled from a Bloks screen.";
                AbstractC36971HgL.A02(str, str2);
                return null;
            case 23757:
                C118825ig c118825ig9 = c36624HaZ.A03;
                if (c118825ig9 == null) {
                    str = "BKBloksActionScreenDisableChainedNavigationImpl";
                    str2 = "Chained navigation can only be disabled from a Bloks screen.";
                    AbstractC36971HgL.A02(str, str2);
                    return null;
                }
                C36687Hba.A00();
                C36687Hba.A02(c118825ig9);
                J8M j8m = C36687Hba.A00;
                if (j8m == null) {
                    throw AnonymousClass001.A0O();
                }
                if (!j8m.A01.isEmpty()) {
                    AbstractC36971HgL.A00(c118825ig9, AbstractC36434HSp.A00(184), "Navigation chaining must be disabled before any operations are enqueued. Ignoring request to disable.", null);
                    return null;
                }
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                j8m.A00 = num;
                return null;
            default:
                return A1j(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:515:0x0462, code lost:
    
        if (p000X.C0Nt.A05(r8, r3, false) != false) goto L516;
     */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x034e A[LOOP:0: B:471:0x0348->B:473:0x034e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0321 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1j(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) throws IllegalStateException, PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        int i2;
        Object obj;
        Integer num;
        double dFloor;
        Context context;
        HTZ htz;
        Map mapA0E;
        Integer num2;
        String strA00;
        PackageManager packageManager;
        EnumC46651MKd enumC46651MKd;
        C50393OQd c50393OQd;
        EnumC46651MKd enumC46651MKd2;
        String str;
        Iterator it;
        Object next;
        FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE;
        String str2;
        C48659NEy c48659NEy;
        MKY mky;
        C36443HSz c36443HSzA0Y;
        String str3;
        Iterator itA10;
        MSGBloksActivity mSGBloksActivity;
        switch (i) {
            case 22049:
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC44480KxM interfaceC44480KxM = c118825ig.A02;
                C24750yX.A0K(interfaceC44480KxM, "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.host.MSGBloksFragmentHost");
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) interfaceC44480KxM;
                Context context2 = abstractC36523HXa.A00;
                C34640Gcq c34640Gcq = (C34640Gcq) C273318u.A05(context2, 100180);
                C273418w c273418wA01 = C273318u.A01(context2, 100176);
                String strA0i = AbstractC44811L6q.A0i(c44871L9k.A00, 0);
                C24750yX.A0F(strA0i);
                Integer numA00 = AbstractC28071Cf.A00(AbstractC93754aD.A0t(strA0i));
                c34640Gcq.A00();
                InterfaceC44543KyP interfaceC44543KyPA0J = A0J(c44871L9k);
                InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 2);
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context2);
                c34640Gcq.A01(context2, fbUserSessionA0M, new GmH(fbUserSessionA0M, abstractC36523HXa, c273418wA01, c36624HaZ, interfaceC44543KyPA0J, interfaceC44543KyPA00, numA00), numA00);
                return null;
            case 22238:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA01 instanceof LD7) {
                    A05(abstractC36523HXaA01).onBackPressed();
                    return null;
                }
                return null;
            case 22239:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA012 instanceof LD7) {
                    LD7 ld7 = (LD7) abstractC36523HXaA012;
                    C0X0 c0x0 = ld7.A02;
                    if (c0x0.A0T() > 0) {
                        c0x0.A0v();
                        return null;
                    }
                    FragmentActivity fragmentActivityRequireActivity = ld7.A01.requireActivity();
                    if ((fragmentActivityRequireActivity instanceof MSGBloksActivity) && (mSGBloksActivity = (MSGBloksActivity) fragmentActivityRequireActivity) != null) {
                        mSGBloksActivity.finish();
                        return null;
                    }
                }
                return null;
            case 22242:
                Context context3 = AbstractC44953LDy.A01(c36624HaZ).A00;
                C24750yX.A0G(context3, 1);
                C1289265n c1289265n = (C1289265n) C28231Dh.A01(context3, 68269);
                C51S c51s = (C51S) C28231Dh.A01(context3, 65901);
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.Number");
                ThreadKey threadKeyA05 = c51s.A05(UserKey.A00(Long.valueOf(((Number) objA02).longValue())));
                if (threadKeyA05 == null) {
                    throw AnonymousClass001.A0O();
                }
                EnumC28021Bz enumC28021Bz = EnumC28021Bz.A0Q;
                Activity activityA07 = AbstractC44812L6r.A07(context3);
                if (activityA07 != null) {
                    activityA07.overridePendingTransition(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f010070);
                }
                AbstractC93754aD.A13(context3);
                Intent intentA05 = c1289265n.A03.A05(threadKeyA05, enumC28021Bz);
                intentA05.putExtra(AbstractC76793hO.A00(15), false);
                intentA05.putExtra(AbstractC76793hO.A00(98), true);
                intentA05.putExtra("trigger", "Bloks");
                intentA05.putExtra(AbstractC76793hO.A00(40), false);
                AbstractC22362AkN.A15(context3, intentA05, c1289265n.A01);
                return null;
            case 22243:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                HTZ htz2 = (HTZ) c44871L9k.A00.get(0);
                if (htz2 == null) {
                    throw AnonymousClass001.A0P("Check failed.");
                }
                long j = htz2.getLong(36, 0L);
                if (j == 0) {
                    throw AnonymousClass001.A0P("Check failed.");
                }
                boolean z = htz2.getBoolean(35, false);
                String strA11 = AbstractC22357AkI.A11(htz2, "Bloks", 38);
                Context context4 = abstractC36523HXaA013.A00;
                ThreadKey threadKeyA052 = ((C51S) AbstractC93744aC.A0c(context4, 1, 65901)).A05(AbstractC93744aC.A0P(j));
                C1289265n c1289265n2 = (C1289265n) AbstractC93744aC.A0c(context4, 1, 68269);
                if (threadKeyA052 == null) {
                    throw AnonymousClass001.A0O();
                }
                C1289265n.A03(threadKeyA052, null, null, c1289265n2, strA11, z);
                return null;
            case 22541:
                MediaPlayer mediaPlayer = AbstractC26633Cgy.A00.A00;
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    return null;
                }
                return null;
            case 22847:
                return AbstractC48600NBq.A00(c36624HaZ, c44871L9k);
            case 22952:
                return A02(c36624HaZ, c44871L9k);
            case 23274:
                Object objA022 = c44871L9k.A02(0);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Number");
                dFloor = Math.abs(((Number) objA022).doubleValue());
                return AbstractC36807Hdb.A00(dFloor);
            case 23275:
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Number");
                dFloor = Math.ceil(((Number) objA023).doubleValue());
                return AbstractC36807Hdb.A00(dFloor);
            case 23276:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.Number");
                dFloor = Math.floor(((Number) objA024).doubleValue());
                return AbstractC36807Hdb.A00(dFloor);
            case 23341:
                Object objA025 = c44871L9k.A02(0);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) objA025;
                Object objA026 = c44871L9k.A02(1);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.String");
                boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(2));
                if (str4.length() == 0) {
                    throw AnonymousClass001.A0L("Input string cannot be empty");
                }
                if (!C24750yX.areEqual(objA026, "SHA256")) {
                    throw AnonymousClass001.A0L("Unsupported hashing algorithm");
                }
                byte[] bArrA1Z = AbstractC93744aC.A1Z(str4, AnonymousClass062.A01);
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(bArrA1Z, 0, bArrA1Z.length);
                byte[] bArrDigest = messageDigest.digest();
                if (!zA01) {
                    C24750yX.A0F(bArrDigest);
                    return AbstractC061004r.A06(C55325Rfb.A00, bArrDigest);
                }
                String strA0m = AbstractC44811L6q.A0m(bArrDigest);
                C24750yX.A0F(strA0m);
                return strA0m;
            case 23410:
                int iA03 = 0;
                Object objA027 = c44871L9k.A02(0);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.String");
                String str5 = (String) objA027;
                Pattern pattern = NKW.A05;
                int iA02 = AbstractC44810L6p.A02(str5, 0);
                for (int i3 = 0; i3 < iA02; i3++) {
                    iA03 += AbstractC44815L6u.A03(iA02, i3, str5);
                }
                return Boolean.valueOf(iA03 % 10 == 0);
            case 23418:
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 != null && (context = c118825ig2.A00) != null) {
                    AbstractC47876Mpl abstractC47876Mpl = (AbstractC47876Mpl) AbstractC29061Hl.A06(AbstractC93764aE.A08(context), 132466);
                    C24750yX.A0G(abstractC47876Mpl, 3);
                    Object objA028 = c44871L9k.A02(0);
                    if ((objA028 instanceof HTZ) && (htz = (HTZ) objA028) != null) {
                        String strA0H = htz.A0H();
                        String string = htz.getString(45);
                        String string2 = htz.getString(44);
                        if (string2 == null) {
                            string2 = "UNSUPPORTED";
                        }
                        String strA0G = htz.A0G();
                        String string3 = htz.getString(43);
                        String string4 = htz.getString(42);
                        String strA0I = htz.A0I();
                        Object obj2 = htz.A06.get(40);
                        if (!(obj2 instanceof Map) || (mapA0E = (Map) obj2) == null) {
                            mapA0E = C05A.A0E();
                        }
                        InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
                        Locale locale = Locale.getDefault();
                        C24750yX.A0C(locale);
                        String strA0u = AbstractC44810L6p.A0u(locale, string2);
                        if (strA0u.equals("FACEBOOK")) {
                            num2 = C0RG.A00;
                        } else if (strA0u.equals("MESSENGER")) {
                            num2 = C0RG.A01;
                        } else if (strA0u.equals("INSTAGRAM")) {
                            num2 = C0RG.A0C;
                        } else if (strA0u.equals("BARCELONA")) {
                            num2 = C0RG.A0N;
                        } else {
                            if (!strA0u.equals("UNSUPPORTED")) {
                                throw AnonymousClass001.A0L(strA0u);
                            }
                            num2 = C0RG.A0Y;
                        }
                        int iIntValue = num2.intValue();
                        String str6 = "";
                        Uri uriA0F = AbstractC93734aB.A0F(iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? "" : "https://www.threads.com/inter_app/redirect" : "https://www.instagram.com/inter_app/redirect" : "https://www.messenger.com/inter_app/redirect" : AbstractC22351AkC.A00(555));
                        if (string3 == null) {
                            string3 = "";
                        }
                        if (strA0H == null) {
                            strA0H = "";
                        }
                        if (strA0G == null) {
                            strA0G = "";
                        }
                        LinkedHashMap linkedHashMapA0m = AbstractC44813L6s.A0m(C18M.A00(176), strA0G, mapA0E);
                        if (string == null) {
                            string = "";
                        }
                        if (strA0I == null) {
                            strA0I = "";
                        }
                        Uri uriA04 = C0C4.A04(strA0I);
                        Map mapA0E2 = C05A.A0E();
                        C24750yX.A0G(mapA0E2, 13);
                        if (iIntValue == 0) {
                            Uri uri = C8E0.A00;
                            PackageManager packageManager2 = context.getPackageManager();
                            strA00 = "com.facebook.katana";
                            if (packageManager2 == null || !C0Nt.A05(packageManager2, "com.facebook.katana", false)) {
                                PackageManager packageManager3 = context.getPackageManager();
                                strA00 = "com.facebook.wakizashi";
                                if (packageManager3 == null || !C0Nt.A05(packageManager3, "com.facebook.wakizashi", false)) {
                                    packageManager = context.getPackageManager();
                                    strA00 = "com.facebook.lite";
                                    if (packageManager != null) {
                                    }
                                    C0K4 c0k4 = abstractC47876Mpl.A00;
                                    C48659NEy c48659NEy2 = (C48659NEy) c0k4.getValue();
                                    MKY mky2 = MKY.INITIATOR_APP_DEEPLINK_INIT;
                                    C0HY c0hy = C48659NEy.A02;
                                    if (str6.equals("com.facebook.katana")) {
                                    }
                                }
                            }
                            str6 = strA00;
                            C0K4 c0k42 = abstractC47876Mpl.A00;
                            C48659NEy c48659NEy22 = (C48659NEy) c0k42.getValue();
                            MKY mky22 = MKY.INITIATOR_APP_DEEPLINK_INIT;
                            C0HY c0hy2 = C48659NEy.A02;
                            if (str6.equals("com.facebook.katana")) {
                            }
                        } else if (iIntValue == 1) {
                            Uri uri2 = C8E0.A00;
                            strA00 = "com.facebook.orca";
                            PackageManager packageManager4 = context.getPackageManager();
                            if (packageManager4 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            packageManager4.getPackageInfo("com.facebook.orca", 128);
                            str6 = strA00;
                            C0K4 c0k422 = abstractC47876Mpl.A00;
                            C48659NEy c48659NEy222 = (C48659NEy) c0k422.getValue();
                            MKY mky222 = MKY.INITIATOR_APP_DEEPLINK_INIT;
                            C0HY c0hy22 = C48659NEy.A02;
                            if (str6.equals("com.facebook.katana")) {
                            }
                        } else if (iIntValue != 3) {
                            if (iIntValue != 2) {
                                C18960nH.A0E("FxDeeplinkUtil", "Unsupported target app");
                            } else {
                                Uri uri3 = C8E0.A00;
                                PackageManager packageManager5 = context.getPackageManager();
                                strA00 = "com.instagram.android";
                                if (packageManager5 == null || !C0Nt.A05(packageManager5, "com.instagram.android", false)) {
                                    String strA002 = AnonymousClass000.A00(64);
                                    if (packageManager5 != null) {
                                        break;
                                    }
                                }
                                packageManager = context.getPackageManager();
                                if (packageManager == null || !C0Nt.A05(packageManager, "com.instagram.android", false)) {
                                    strA00 = AnonymousClass000.A00(64);
                                    if (packageManager != null && C0Nt.A05(packageManager, strA00, false)) {
                                    }
                                }
                                str6 = strA00;
                            }
                            C0K4 c0k4222 = abstractC47876Mpl.A00;
                            C48659NEy c48659NEy2222 = (C48659NEy) c0k4222.getValue();
                            MKY mky2222 = MKY.INITIATOR_APP_DEEPLINK_INIT;
                            C0HY c0hy222 = C48659NEy.A02;
                            enumC46651MKd = (str6.equals("com.facebook.katana") || str6.equals("com.facebook.wakizashi")) ? EnumC46651MKd.FACEBOOK : (str6.equals("com.instagram.android") || str6.equals(AnonymousClass000.A00(64))) ? EnumC46651MKd.INSTAGRAM : (str6.equals("com.instagram.barcelona") || str6.equals("com.instagram.barcelona.debug")) ? EnumC46651MKd.BARCELONA : str6.equals("com.facebook.orca") ? EnumC46651MKd.MESSENGER : (str6.equals("com.facebook.stella") || str6.equals(AnonymousClass000.A00(19))) ? EnumC46651MKd.STELLA : str6.equals("com.oculus.twilight") ? EnumC46651MKd.TWILIGHT : EnumC46651MKd.UNSUPPORTED;
                            c50393OQd = (C50393OQd) abstractC47876Mpl;
                            enumC46651MKd2 = c50393OQd.A00;
                            str = strA0H;
                            c48659NEy2222.A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, mky2222, str, string, mapA0E2);
                            if (string4 != null || string4.length() == 0) {
                                C4KO c4ko = (C4KO) C273418w.A0D(c50393OQd.A01);
                                String strA003 = C18M.A00(506);
                                CallerContext callerContextA0B = CallerContext.A0B("FxDeeplinkUtil");
                                boolean zA1W = C18O.A1W(num2, C0RG.A0N);
                                c4ko.A0E().A04(strA003, callerContextA0B.A0G());
                                C4KO.A03(callerContextA0B, c4ko, strA003);
                                it = c4ko.A0F().A01.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = null;
                                    } else {
                                        next = it.next();
                                        FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE2 = (FxCalAccountInternalOnlyDONOTUSE) next;
                                        if (!C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE2.A04, string3) || (zA1W && !C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE2.A01, "THREADS"))) {
                                        }
                                    }
                                }
                                fxCalAccountInternalOnlyDONOTUSE = (FxCalAccountInternalOnlyDONOTUSE) next;
                                str2 = fxCalAccountInternalOnlyDONOTUSE != null ? fxCalAccountInternalOnlyDONOTUSE.A01 : null;
                                if (!C24750yX.areEqual(str2, "INSTAGRAM") || C24750yX.areEqual(str2, "THREADS")) {
                                    string4 = fxCalAccountInternalOnlyDONOTUSE.A02;
                                } else {
                                    if (fxCalAccountInternalOnlyDONOTUSE != null) {
                                        string4 = fxCalAccountInternalOnlyDONOTUSE.A00;
                                    }
                                    c48659NEy = (C48659NEy) c0k4222.getValue();
                                    mky = MKY.INITIATOR_APP_NO_ACCOUNT_FOUND;
                                    mapA0E2 = C18O.A0x("LINKAGE_CACHE_ACCOUNT_COUNT", String.valueOf(((C4KO) C273418w.A0D(c50393OQd.A01)).A0I(CallerContext.A0B("FxDeeplinkUtil"), strA003).size()));
                                    c48659NEy.A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, mky, str, string, mapA0E2);
                                    if (interfaceC44543KyPA0B != null) {
                                        c36443HSzA0Y = AbstractC44810L6p.A0Y();
                                        str3 = "FAILURE";
                                        AbstractC44812L6r.A1S(c36624HaZ, c36443HSzA0Y, interfaceC44543KyPA0B, str3, 0);
                                        return null;
                                    }
                                }
                                if (string4 != null) {
                                    c48659NEy = (C48659NEy) c0k4222.getValue();
                                    mky = MKY.INITIATOR_APP_NO_ACCOUNT_FOUND;
                                    mapA0E2 = C18O.A0x("LINKAGE_CACHE_ACCOUNT_COUNT", String.valueOf(((C4KO) C273418w.A0D(c50393OQd.A01)).A0I(CallerContext.A0B("FxDeeplinkUtil"), strA003).size()));
                                }
                                c48659NEy.A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, mky, str, string, mapA0E2);
                                if (interfaceC44543KyPA0B != null) {
                                }
                            }
                            Uri.Builder builderA03 = AbstractC44811L6q.A03(uriA0F.toString());
                            builderA03.appendQueryParameter("account_id", string4);
                            builderA03.appendQueryParameter("initiator_app", enumC46651MKd2.name());
                            builderA03.appendQueryParameter(C18M.A00(1209), "xepf");
                            itA10 = AnonymousClass001.A10(linkedHashMapA0m);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                builderA03.appendQueryParameter(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                            }
                            if (str6.length() <= 0) {
                                Intent intent = new Intent("android.intent.action.VIEW", C0C4.A04(AbstractC44811L6q.A0U(builderA03)));
                                Set setEntrySet = mapA0E2.entrySet();
                                Iterator it2 = setEntrySet.iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(it2);
                                    intent.putExtra(AnonymousClass001.A0j(entryA132), AnonymousClass001.A1U(entryA132.getValue()));
                                }
                                Iterator it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entryA133 = AnonymousClass001.A13(it3);
                                    intent.putExtra(AnonymousClass001.A0j(entryA133), AnonymousClass001.A0i(entryA133));
                                }
                                intent.setPackage(str6);
                                boolean zA08 = AbstractC10200Or.A08(context, intent);
                                C48659NEy c48659NEy3 = (C48659NEy) c0k4222.getValue();
                                if (!zA08) {
                                    c48659NEy3.A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, MKY.INITIATOR_APP_DEEPLINK_TRIGGER_FAILURE, str, string, mapA0E2);
                                    if (interfaceC44543KyPA0B != null) {
                                        AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyPA0B, "FAILURE", 0);
                                    }
                                    C18960nH.A0E("FxDeeplinkUtil", AbstractC10760Rg.A14("Launching ", str6, " failed for ", strA0H, " : ", strA0H, '.'));
                                    return null;
                                }
                                c48659NEy3.A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, MKY.INITIATOR_APP_DEEPLINK_TRIGGER_SUCCESS, str, string, mapA0E2);
                                if (interfaceC44543KyPA0B != null) {
                                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                                    str3 = "SUCCESS";
                                    AbstractC44812L6r.A1S(c36624HaZ, c36443HSzA0Y, interfaceC44543KyPA0B, str3, 0);
                                    return null;
                                }
                            } else if (uriA04 != null) {
                                if (AbstractC10200Or.A0B(context, new Intent("android.intent.action.VIEW", C0C4.A04(uriA04.toString())))) {
                                    ((C48659NEy) c0k4222.getValue()).A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, MKY.INITIATOR_APP_FALLBACK_DEEPLINK_TRIGGER_SUCCESS, str, string, mapA0E2);
                                    if (interfaceC44543KyPA0B != null) {
                                        c36443HSzA0Y = AbstractC44810L6p.A0Y();
                                        str3 = "OPEN_FALLBACK_URL_SUCCESS";
                                        AbstractC44812L6r.A1S(c36624HaZ, c36443HSzA0Y, interfaceC44543KyPA0B, str3, 0);
                                        return null;
                                    }
                                } else {
                                    C18960nH.A0E("FxDeeplinkUtil", AbstractC10760Rg.A0y("Launching fallback URL failed for ", strA0H, " : ", strA0H, '.'));
                                    c48659NEy = (C48659NEy) c0k4222.getValue();
                                    mky = MKY.INITIATOR_APP_FALLBACK_DEEPLINK_TRIGGER_SUCCESS;
                                    c48659NEy.A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, mky, str, string, mapA0E2);
                                    if (interfaceC44543KyPA0B != null) {
                                    }
                                }
                            }
                        } else {
                            Uri uri4 = C8E0.A00;
                            PackageManager packageManager6 = context.getPackageManager();
                            strA00 = "com.instagram.barcelona";
                            if ((packageManager6 != null && C0Nt.A05(packageManager6, "com.instagram.barcelona", false)) || (packageManager6 != null && C0Nt.A05(packageManager6, "com.instagram.barcelona.debug", false))) {
                                packageManager = context.getPackageManager();
                                if (packageManager == null || !C0Nt.A05(packageManager, "com.instagram.barcelona", false)) {
                                    strA00 = "com.instagram.barcelona.debug";
                                    if (packageManager != null) {
                                    }
                                }
                                str6 = strA00;
                            }
                            C0K4 c0k42222 = abstractC47876Mpl.A00;
                            C48659NEy c48659NEy22222 = (C48659NEy) c0k42222.getValue();
                            MKY mky22222 = MKY.INITIATOR_APP_DEEPLINK_INIT;
                            C0HY c0hy2222 = C48659NEy.A02;
                            if (str6.equals("com.facebook.katana")) {
                                c50393OQd = (C50393OQd) abstractC47876Mpl;
                                enumC46651MKd2 = c50393OQd.A00;
                                str = strA0H;
                                c48659NEy22222.A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, mky22222, str, string, mapA0E2);
                                if (string4 != null) {
                                }
                                C4KO c4ko2 = (C4KO) C273418w.A0D(c50393OQd.A01);
                                String strA0032 = C18M.A00(506);
                                CallerContext callerContextA0B2 = CallerContext.A0B("FxDeeplinkUtil");
                                boolean zA1W2 = C18O.A1W(num2, C0RG.A0N);
                                c4ko2.A0E().A04(strA0032, callerContextA0B2.A0G());
                                C4KO.A03(callerContextA0B2, c4ko2, strA0032);
                                it = c4ko2.A0F().A01.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                    }
                                }
                                fxCalAccountInternalOnlyDONOTUSE = (FxCalAccountInternalOnlyDONOTUSE) next;
                                if (fxCalAccountInternalOnlyDONOTUSE != null) {
                                }
                                if (C24750yX.areEqual(str2, "INSTAGRAM")) {
                                }
                                string4 = fxCalAccountInternalOnlyDONOTUSE.A02;
                                if (string4 != null) {
                                    Uri.Builder builderA032 = AbstractC44811L6q.A03(uriA0F.toString());
                                    builderA032.appendQueryParameter("account_id", string4);
                                    builderA032.appendQueryParameter("initiator_app", enumC46651MKd2.name());
                                    builderA032.appendQueryParameter(C18M.A00(1209), "xepf");
                                    itA10 = AnonymousClass001.A10(linkedHashMapA0m);
                                    while (itA10.hasNext()) {
                                    }
                                    if (str6.length() <= 0) {
                                    }
                                }
                                c48659NEy.A00(uriA0F, uriA0F, enumC46651MKd, enumC46651MKd2, mky, str, string, mapA0E2);
                                if (interfaceC44543KyPA0B != null) {
                                }
                            }
                        }
                    }
                }
                return null;
            case 23446:
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.String");
                String str7 = (String) objA029;
                Integer num3 = C0RG.A00;
                List list = c44871L9k.A00;
                if (list.size() > 1 && (obj = list.get(1)) != null) {
                    String strA2M = A2M((HTZ) obj, A2Q(num3));
                    C24750yX.A0C(strA2M);
                    Integer[] numArrA00 = C0RG.A00(4);
                    int length = numArrA00.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length) {
                            num = numArrA00[i4];
                            if (!C24750yX.areEqual(A2Q(num), strA2M)) {
                                i4++;
                            }
                        } else {
                            num = num3;
                        }
                    }
                    num3 = num;
                }
                byte[] bArrA1Z2 = AbstractC44812L6r.A1Z(str7);
                switch (num3.intValue()) {
                    case 1:
                        i2 = 8;
                        break;
                    case 2:
                        i2 = 1;
                        break;
                    case 3:
                        i2 = 2;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                return Base64.encodeToString(bArrA1Z2, i2);
            case 23699:
                return AbstractC104534v3.A01();
            case 23830:
                AbstractC44953LDy.A01(c36624HaZ);
                AbstractC272018e.A05(100149);
                HTZ htz3 = (HTZ) c44871L9k.A02(0);
                String string5 = htz3.getString(42);
                if (string5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0F = htz3.A0F();
                if (strA0F == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                List listAwH = htz3.AwH(41);
                if (listAwH == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC44543KyP interfaceC44543KyPA0C = htz3.A0C();
                InterfaceC44543KyP interfaceC44543KyPA0B2 = htz3.A0B();
                InterfaceC44543KyP interfaceC44543KyPA0A = htz3.A0A();
                FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
                MjJ.A00.post(new RunnableC50074OBm(c36624HaZ, interfaceC44543KyPA0A));
                GQ8.A01(fbUserSessionA00, new C49593Nr8(c36624HaZ, interfaceC44543KyPA0C, interfaceC44543KyPA0B2), string5, strA0F, listAwH);
                return null;
            default:
                throw new IllegalArgumentException(String.format("No implementation bound to key: %s", Integer.valueOf(i)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:361:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1k(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        Context context;
        NjM njM;
        String str;
        String strA0i;
        boolean zA1X;
        String strA0i2;
        int iHashCode;
        List listA02;
        FbUserSession fbUserSessionA00;
        R97 r97;
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxUA01;
        Context context2;
        switch (i) {
            case 20355:
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Object objA022 = c44871L9k.A02(1);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue = ((Number) objA022).floatValue();
                boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(2));
                C22873At5 c22873At5 = (C22873At5) HYL.A06((HTZ) objA02, A0A(c36624HaZ, c44871L9k, 3));
                if (c22873At5 != null) {
                    Context context3 = HY0.A00().A00;
                    C24750yX.A0C(context3);
                    int iA00 = (int) AbstractC41124JcZ.A00(context3, fFloatValue);
                    if (!C2IO.A03()) {
                        throw AnonymousClass001.A0T("setYOffset cannot be called from  a background thread!");
                    }
                    if (!C2IO.A03()) {
                        throw AnonymousClass001.A0T("Cannot getScroll off the main thread!");
                    }
                    C22873At5.A00(c22873At5, 0, iA00 - c22873At5.A02.A05, zA01);
                    return null;
                }
                return null;
            case 20361:
                C131276Fw c131276Fw = (C131276Fw) C272118f.A01(66885);
                Object objA023 = c44871L9k.A02(1);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Reference reference = (Reference) A09(c131276Fw, c36624HaZ.A03, (HTZ) objA023).A0D.get(BKBloksSubtitlePlugin.class);
                BKBloksSubtitlePlugin bKBloksSubtitlePlugin = (BKBloksSubtitlePlugin) (reference != null ? BKBloksSubtitlePlugin.class.cast(reference.get()) : null);
                if (bKBloksSubtitlePlugin != null) {
                    return Boolean.valueOf(bKBloksSubtitlePlugin.A08);
                }
                return null;
            case 20363:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz = (HTZ) objA024;
                C24750yX.A0G(htz, 0);
                String strA0E = htz.A0E();
                if (strA0E == null) {
                    throw AnonymousClass001.A0O();
                }
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig == null || (viewOnAttachStateChangeListenerC54165QxUA01 = HYL.A01(c118825ig, strA0E)) == null) {
                    return false;
                }
                R97 r972 = viewOnAttachStateChangeListenerC54165QxUA01.A02;
                return Boolean.valueOf(C24750yX.A0R(r972 != null ? Float.valueOf(r972.A02.BOO()) : null, 0.0f));
            case 20364:
                Object objA025 = c44871L9k.A02(1);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                C6IX c6ixA06 = A09((C131276Fw) C272118f.A01(66885), c36624HaZ.A03, (HTZ) objA025).A06();
                if (c6ixA06 != null) {
                    return C7Zh.A01(c6ixA06);
                }
                return null;
            case 20366:
                Object objValueOf = AbstractC156337Ut.A00(C0RG.A00);
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 != null) {
                    Object objA00 = c44871L9k.A00();
                    C24750yX.A0K(objA00, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                    HTZ htz2 = (HTZ) objA00;
                    C24750yX.A0G(htz2, 0);
                    String strA0E2 = htz2.A0E();
                    if (strA0E2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxUA012 = HYL.A01(c118825ig2, strA0E2);
                    if (viewOnAttachStateChangeListenerC54165QxUA012 != null) {
                        return AbstractC156337Ut.A00(viewOnAttachStateChangeListenerC54165QxUA012.A03);
                    }
                }
                return objValueOf;
            case 20368:
                C131276Fw c131276Fw2 = (C131276Fw) C272118f.A01(66885);
                Object objA026 = c44871L9k.A02(1);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                C167227rv c167227rvA09 = A09(c131276Fw2, c36624HaZ.A03, (HTZ) objA026);
                C24750yX.A0G(c167227rvA09, 0);
                return Integer.valueOf(c167227rvA09.A02());
            case 20369:
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 != null) {
                    HTZ htzA0G = A0G(c44871L9k, 0);
                    C24750yX.A0G(htzA0G, 0);
                    String strA0E3 = htzA0G.A0E();
                    if (strA0E3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxUA013 = HYL.A01(c118825ig3, strA0E3);
                    if (viewOnAttachStateChangeListenerC54165QxUA013 != null && (r97 = viewOnAttachStateChangeListenerC54165QxUA013.A02) != null && (objValueOf = Integer.valueOf(r97.A02.Ahp())) != null) {
                        return objValueOf;
                    }
                }
                return 0;
            case 20372:
                return A1d(c36624HaZ, c44871L9k);
            case 20373:
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 != null) {
                    return A2A(c44871L9k, c118825ig4);
                }
                return null;
            case 20374:
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 != null) {
                    return A29(c44871L9k, c118825ig5);
                }
                return null;
            case 20375:
                Number number = (Number) c44871L9k.A02(1);
                Object objA027 = c44871L9k.A02(2);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                C167227rv c167227rvA092 = A09((C131276Fw) C272118f.A01(66885), c36624HaZ.A03, (HTZ) objA027);
                C24750yX.A0F(number);
                int iIntValue = number.intValue();
                C24750yX.A0G(c167227rvA092, 0);
                C6JV c6jv = new C6JV(EnumC105054wK.A2g, iIntValue);
                C6IC c6icA07 = c167227rvA092.A07();
                if (c6icA07 != null) {
                    c6icA07.A0A(c6jv);
                    return null;
                }
                return null;
            case 20376:
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 != null) {
                    Object objA002 = c44871L9k.A00();
                    C24750yX.A0K(objA002, "null cannot be cast to non-null type kotlin.Number");
                    int iA01 = AnonymousClass001.A01(objA002);
                    Object objA01 = c44871L9k.A01();
                    C24750yX.A0K(objA01, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                    HTZ htz3 = (HTZ) objA01;
                    C24750yX.A0G(htz3, 0);
                    String strA0E4 = htz3.A0E();
                    if (strA0E4 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxUA014 = HYL.A01(c118825ig6, strA0E4);
                    if (viewOnAttachStateChangeListenerC54165QxUA014 != null) {
                        R97 r973 = viewOnAttachStateChangeListenerC54165QxUA014.A02;
                        if (r973 != null) {
                            r973.A02.Cud(iA01);
                        }
                        return C0Es.A00;
                    }
                }
                return null;
            case 20378:
                Object obj = c44871L9k.A00.get(0);
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.bloks.foa.visibility.ViewpointSnapshotWithData");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = ((C36847HeI) obj).A01;
                C24750yX.A0C(l);
                return Long.valueOf(jCurrentTimeMillis - l.longValue());
            case 20379:
                Object objA028 = c44871L9k.A02(0);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type com.bloks.foa.visibility.ViewpointSnapshotWithData");
                return Boolean.valueOf(((C36847HeI) objA028).A02);
            case 20380:
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type com.bloks.foa.visibility.ViewpointSnapshotWithData");
                return Float.valueOf(((C36847HeI) objA029).A00);
            case 20483:
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 != null) {
                    return A0u(c118825ig7, c36624HaZ, c44871L9k);
                }
                return null;
            case 20484:
                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) ((N1W) C272118f.A01(132398)).A00.A00.get()), C1OD.A02, "messenger_onboarding_event");
                LO9 lo9 = new LO9();
                lo9.A01(C2KN.A0C, "major_surface");
                lo9.A01(C2KO.A09, "minor_surface");
                lo9.A01(EnumC131656Hr.A04, "entry_point");
                LOA loa = new LOA();
                loa.A01(EnumC81693qi.A15, "type");
                LOB lob = new LOB();
                lob.A02(loa, "button");
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A0C();
                    C62112rg.A01(lo9, lob, c62112rgA00);
                    c62112rgA00.Beo();
                }
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 != null && (context2 = c118825ig8.A00) != null) {
                    ((MXD) AbstractC272018e.A07(context2, 82430)).A00();
                    return true;
                }
                return null;
            case 20485:
                ((N1W) C272118f.A01(132398)).A01(false, true);
                C118825ig c118825ig9 = c36624HaZ.A03;
                if (c118825ig9 != null) {
                    return A19(c118825ig9, c44871L9k);
                }
                return null;
            case 20487:
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                if (!((MobileConfigUnsafeContext) C37601jo.A00((C37601jo) AbstractC47478Min.A00.A00.get())).Ac4(36323586394444115L)) {
                    AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP);
                    return null;
                }
                C118825ig c118825ig10 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig10, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                Context context4 = c118825ig10.A00;
                C24750yX.A0C(context4);
                FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context4, FragmentActivity.class);
                if (fragmentActivity != null) {
                    C0X0 c0x0BH4 = fragmentActivity.BH4();
                    C24750yX.A0C(c0x0BH4);
                    C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
                    c0a7A0F.A0T(new C23333B4d(), C23333B4d.__redex_internal_original_name, android.R.id.content);
                    c0a7A0F.A06();
                    return null;
                }
                return null;
            case 20491:
                return A09.A00(c36624HaZ, c44871L9k);
            case 20492:
                C50e c50e = (C50e) C272118f.A01(49240);
                List list = c44871L9k.A00;
                Boolean bool = (Boolean) list.get(0);
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                String strA0i3 = AbstractC44811L6q.A0i(list, 1);
                if (strA0i3 == null) {
                    strA0i3 = XplatRemoteAsset.UNKNOWN;
                }
                Boolean bool2 = (Boolean) list.get(2);
                if (bool2 != null && bool2.booleanValue()) {
                    c50e.A0C(C1BN.A02(), AbstractC56223RyW.A00(114));
                }
                if (zBooleanValue) {
                    c50e.A0E(strA0i3);
                    return null;
                }
                c50e.A0F(strA0i3);
                return null;
            case 20637:
                njM = (NjM) C273318u.A05(AbstractC44953LDy.A01(c36624HaZ).A00, 131401);
                strA0i = AbstractC066106z.A00().toString();
                C24750yX.A0C(strA0i);
                zA1X = false;
                C118825ig c118825ig11 = c36624HaZ.A03;
                if (c118825ig11 != null && (fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig11)) != null && !((FbUserSessionImpl) fbUserSessionA00).A04) {
                    zA1X = C18N.A1X(C1CO.A03(), 72342908715476229L);
                }
                str = "fx_access__messenger_android_access_library_bloks_native_auth";
                if (zA1X) {
                    new C41647Jl4().A01(c36624HaZ, c44871L9k, str, strA0i);
                    return C0Es.A00;
                }
                C24750yX.A0G(str, 2);
                List list2 = c44871L9k.A00;
                strA0i2 = AbstractC44811L6q.A0i(list2, 0);
                if (strA0i2 == null) {
                    strA0i2 = "";
                }
                String strA0i4 = AbstractC44811L6q.A0i(list2, 1);
                String str2 = strA0i4 != null ? strA0i4 : "";
                InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 2);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                iHashCode = strA0i2.hashCode();
                if (iHashCode == 69888) {
                    if (iHashCode != 561774310) {
                        if (iHashCode == 2032871314 && strA0i2.equals("Instagram")) {
                            listA02 = njM.A08(str2, str);
                        } else {
                            arrayListA0t.addAll(NjM.A00(njM));
                            arrayListA0t.addAll(njM.A08(str2, str));
                            arrayListA0t.addAll(NjM.A01(njM));
                            listA02 = NjM.A02(njM, str);
                        }
                    } else if (strA0i2.equals("Facebook")) {
                        arrayListA0t.addAll(NjM.A00(njM));
                        listA02 = NjM.A01(njM);
                    }
                } else if (strA0i2.equals("FRL")) {
                    listA02 = NjM.A02(njM, str);
                }
                arrayListA0t.addAll(listA02);
                AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyPA00, arrayListA0t, 0);
                return null;
            case 20638:
                C118825ig c118825ig12 = c36624HaZ.A03;
                if (c118825ig12 != null && (context = c118825ig12.A00) != null) {
                    njM = (NjM) AbstractC272018e.A07(context, 131401);
                    str = (String) A2K(c44871L9k.A00, 3);
                    strA0i = C18P.A0i();
                    FbUserSession fbUserSessionA002 = AbstractC36939Hfp.A00(c118825ig12);
                    if (fbUserSessionA002 != null && !((FbUserSessionImpl) fbUserSessionA002).A04) {
                        zA1X = C18N.A1X(C1CO.A03(), 72342908715476229L);
                        if (zA1X) {
                        }
                    }
                    C24750yX.A0G(str, 2);
                    List list22 = c44871L9k.A00;
                    strA0i2 = AbstractC44811L6q.A0i(list22, 0);
                    if (strA0i2 == null) {
                    }
                    String strA0i42 = AbstractC44811L6q.A0i(list22, 1);
                    if (strA0i42 != null) {
                    }
                    InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 2);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    iHashCode = strA0i2.hashCode();
                    if (iHashCode == 69888) {
                    }
                    arrayListA0t2.addAll(listA02);
                    AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyPA002, arrayListA0t2, 0);
                    return null;
                }
                return null;
            default:
                return A2C(c44871L9k, c36624HaZ, i);
        }
    }

    public static Object A1l(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        C40214J5c c40214J5c;
        Context context;
        Context context2;
        Context context3;
        Activity activityA07;
        Context context4;
        Activity activityA072;
        Context context5;
        FragmentActivity fragmentActivityA05;
        Object objA00;
        String str;
        String strA0j;
        double dDoubleValue;
        C40214J5c c40214J5c2;
        Object objA0u;
        Context context6;
        int i2;
        switch (i) {
            case 19908:
                C118825ig c118825ig = c36624HaZ.A03;
                C24750yX.A0K(c118825ig, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                Context context7 = c118825ig.A00;
                C24750yX.A0C(context7);
                AbstractC10200Or.A09(context7, ((J78) AbstractC272018e.A07(context7, 115217)).A00(EnumC46559MFm.PAYMENT_TRANSACTIONS));
                return null;
            case 19909:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                C118825ig c118825ig2 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig2, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                C24750yX.A0G(c118825ig2, 0);
                LBO lbo = (LBO) c118825ig2.A00(R.id._name_removed__res_0x7f0b0257);
                if (abstractC36523HXaA01 instanceof LD7) {
                    return A27(c44871L9k, lbo, c36624HaZ);
                }
                return null;
            case 19910:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                C118825ig c118825ig3 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig3, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                C24750yX.A0G(c118825ig3, 0);
                LBO lbo2 = (LBO) c118825ig3.A00(R.id._name_removed__res_0x7f0b0257);
                if (abstractC36523HXaA012 instanceof LD7) {
                    return A28(c44871L9k, lbo2, c36624HaZ);
                }
                return null;
            case 19912:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                List list = c44871L9k.A00;
                Object obj = list.get(0);
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Number) obj).longValue();
                Object obj2 = list.get(4);
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue2 = ((Number) obj2).longValue();
                if (abstractC36523HXaA013 instanceof LD7) {
                    fragmentActivityA05 = A05(abstractC36523HXaA013);
                    C24750yX.A0K(fragmentActivityA05, "null cannot be cast to non-null type com.facebook.bloks.messenger.activity.MSGBloksActivity");
                } else {
                    fragmentActivityA05 = null;
                }
                AbstractC10200Or.A06(fragmentActivityA05, PaymentRiskVerificationActivity.A1A(fragmentActivityA05, String.valueOf(jLongValue), String.valueOf(jLongValue2)), 0);
                return null;
            case 19916:
                List list2 = c44871L9k.A00;
                return new TreeUpdaterJNI((String) list2.get(0), (HashMap) list2.get(1));
            case 19917:
                List list3 = c44871L9k.A00;
                TreeJNI treeJNI = (TreeJNI) list3.get(0);
                HashMap map = (HashMap) list3.get(1);
                C3ER c3er = TreeUpdaterJNI.Companion;
                C24750yX.A0K(treeJNI, "null cannot be cast to non-null type com.facebook.pando.TreeJNI");
                return new TreeUpdaterJNI(map, treeJNI);
            case 19920:
                TreeJNI treeJNI2 = (TreeJNI) c44871L9k.A00.get(0);
                if (treeJNI2 == null) {
                    return null;
                }
                treeJNI2.maybeUpdateActiveFields();
                return null;
            case 19921:
                List list4 = c44871L9k.A00;
                Object obj3 = list4.get(0);
                C24750yX.A0K(obj3, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                C118825ig c118825ig4 = (C118825ig) obj3;
                Object obj4 = list4.get(1);
                if (obj4 == null) {
                    throw AnonymousClass001.A0T("Tried to publish null TreeUpdater");
                }
                C36713Hc1 c36713Hc1A00 = HYL.A00(c118825ig4, "gql");
                if (c36713Hc1A00 == null) {
                    throw AnonymousClass001.A0T("Pando GraphQL Module not found");
                }
                List listA07 = C24750yX.A07(obj4);
                PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNIGraphQLConsistency = ((IPandoGraphQLService) c36713Hc1A00.A00.A00()).graphQLConsistency();
                if (pandoGraphQLConsistencyJNIGraphQLConsistency == null) {
                    return null;
                }
                pandoGraphQLConsistencyJNIGraphQLConsistency.publishTreeUpdaters(listA07, false);
                return null;
            case 19944:
                AbstractC36523HXa abstractC36523HXaA014 = AbstractC44953LDy.A01(c36624HaZ);
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz = (HTZ) objA02;
                Object objA022 = c44871L9k.A02(1);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
                Context context8 = abstractC36523HXaA014.A00;
                String strA04 = LFN.A04(htz);
                Map mapA02 = LDT.A02((Map) objA022);
                if (mapA02 == null) {
                    mapA02 = C05A.A0E();
                }
                AbstractC48679NHa.A01(context8, strA04, LFN.A02(htz), mapA02);
                return null;
            case 19946:
                AbstractC36523HXa abstractC36523HXaA015 = AbstractC44953LDy.A01(c36624HaZ);
                Object objA002 = c44871L9k.A00();
                C24750yX.A0K(objA002, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz2 = (HTZ) objA002;
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
                Map map2 = (Map) objA01;
                Object objA023 = c44871L9k.A02(3);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue3 = ((Number) objA023).longValue();
                if (htz2.A05 == 13647) {
                    i2 = 45;
                } else {
                    if (!LFN.A07(htz2)) {
                        throw AnonymousClass001.A0L("screen should be an instance of BloksScreenData or BloksScreenV2Data");
                    }
                    i2 = 46;
                }
                long jMax = Math.max(jLongValue3, htz2.getLong(i2, 0L));
                Context context9 = abstractC36523HXaA015.A00;
                String strA042 = LFN.A04(htz2);
                Map mapA022 = LDT.A02(map2);
                if (mapA022 == null) {
                    mapA022 = C05A.A0E();
                }
                AbstractC48679NHa.A02(context9, strA042, LFN.A02(htz2), mapA022, jMax);
                return null;
            case 19949:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.String");
                Object objA025 = c44871L9k.A02(1);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) objA025;
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(2)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                return A22(c36624HaZ, str2, interfaceC44543KyP, (String) objA024);
            case 19951:
                Object objA026 = c44871L9k.A02(0);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.String");
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                return A20(c36624HaZ, (String) objA026, interfaceC44543KyP2);
            case 19954:
                NL5.A00.A01((C47829Mow) AbstractC272018e.A05(131712), C0RG.A00, C05A.A0E(), new C22688Apo(15, c36624HaZ, LDQ.A01(c44871L9k.A00.get(0))));
                return null;
            case 19955:
                NL5.A00.A01((C47829Mow) AbstractC272018e.A05(131712), C0RG.A00, C05A.A0E(), new C22688Apo(16, c36624HaZ, LDQ.A01(c44871L9k.A00.get(0))));
                return null;
            case 19957:
                NL5.A00.A01((C47829Mow) AbstractC272018e.A05(131712), C0RG.A00, C05A.A0E(), new C22472AmC(42, LDQ.A01(c44871L9k.A00.get(0)), c44871L9k.A02(1), c36624HaZ));
                return null;
            case 19958:
                Object objA027 = c44871L9k.A02(1);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.String");
                Object objA028 = c44871L9k.A02(2);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) objA028;
                int iOrdinal = A08((String) objA027).ordinal();
                if (iOrdinal == 0) {
                    DAe.A01(str3);
                    return null;
                }
                if (iOrdinal == 1) {
                    DAe.A03(str3);
                    return null;
                }
                if (iOrdinal != 2) {
                    DAe.A02(str3);
                    return null;
                }
                DAe.A04(str3);
                return null;
            case 19962:
                Object objA003 = c44871L9k.A00();
                C24750yX.A0K(objA003, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) objA003;
                List list5 = c44871L9k.A00;
                String str5 = (String) list5.get(1);
                String str6 = (String) list5.get(2);
                String str7 = (String) list5.get(3);
                String str8 = (String) list5.get(4);
                InterfaceC44543KyP interfaceC44543KyPA01 = LDQ.A01(list5.get(5));
                InterfaceC44543KyP interfaceC44543KyPA012 = LDQ.A01(list5.get(6));
                InterfaceC44543KyP interfaceC44543KyPA013 = LDQ.A01(list5.get(7));
                InterfaceC44543KyP interfaceC44543KyPA014 = LDQ.A01(list5.get(8));
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 == null || (context6 = c118825ig5.A00) == null) {
                    return null;
                }
                AbstractC47337MgP.A00(context6, new CEF(0, interfaceC44543KyPA012, c36624HaZ, interfaceC44543KyPA014, interfaceC44543KyPA01, interfaceC44543KyPA013), (C47829Mow) AbstractC272018e.A05(131712), str4, str5, str6, str7, str8);
                return null;
            case 19968:
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type com.instagram.common.bloks.BloksParseResult");
                Object objA0210 = c44871L9k.A02(1);
                C47829Mow c47829Mow = (C47829Mow) AbstractC272018e.A05(131712);
                C24750yX.A0F(objA0210);
                NL5.A00.A01(c47829Mow, C0RG.A00, C05A.A0E(), new C22687Apn(17, null, c36624HaZ.A03, objA029, objA0210));
                return null;
            case 19969:
                List list6 = c44871L9k.A00;
                NL5.A00.A01((C47829Mow) AbstractC272018e.A05(131712), C0RG.A00, C05A.A0E(), new C22687Apn(18, null, c36624HaZ.A03, list6.get(0), list6.get(1)));
                return null;
            case 19975:
                Object objA0211 = c44871L9k.A02(0);
                C24750yX.A0K(objA0211, "null cannot be cast to non-null type kotlin.String");
                String str9 = (String) objA0211;
                InterfaceC44543KyP interfaceC44543KyPA015 = LDQ.A01(c44871L9k.A00.get(1));
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 == null || (context5 = c118825ig6.A00) == null) {
                    throw AnonymousClass001.A0O();
                }
                C47896Mq6 c47896Mq6 = interfaceC44543KyPA015 != null ? new C47896Mq6(c36624HaZ, interfaceC44543KyPA015) : null;
                String strA0i = C18P.A0i();
                Intent intentA0E = C18N.A0E(context5, MessengerPrivacyFlowBloksActivity.class);
                intentA0E.addFlags(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
                intentA0E.putExtra("redirect_url", str9);
                intentA0E.putExtra("callback_key", strA0i);
                if (c47896Mq6 != null) {
                    ReentrantLock reentrantLock = AbstractC47594Mky.A01;
                    reentrantLock.lock();
                    try {
                        AbstractC47594Mky.A00.put(strA0i, c47896Mq6);
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                AbstractC10200Or.A09(context5, intentA0E);
                return null;
            case 19977:
                Object objA0212 = c44871L9k.A02(0);
                C24750yX.A0K(objA0212, "null cannot be cast to non-null type com.instagram.common.bloks.BloksParseResult");
                Object objA0213 = c44871L9k.A02(1);
                C47829Mow c47829Mow2 = (C47829Mow) AbstractC272018e.A05(131712);
                C24750yX.A0F(objA0213);
                NL5.A00.A01(c47829Mow2, C0RG.A00, C05A.A0E(), new C22687Apn(19, null, c36624HaZ.A03, objA0212, objA0213));
                return null;
            case 19978:
                InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP3);
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 == null || (context4 = c118825ig7.A00) == null || (activityA072 = AbstractC44812L6r.A07(context4)) == null) {
                    return null;
                }
                ((MX2) AbstractC272018e.A07(context4, 131451)).A00(activityA072, new C49802Nzf(c36624HaZ, interfaceC44543KyP3), C0RG.A01);
                return null;
            case 19979:
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 != null) {
                    return A2B(c44871L9k, c118825ig8);
                }
                return null;
            case 19980:
                InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                C118825ig c118825ig9 = c36624HaZ.A03;
                if (c118825ig9 == null || (context3 = c118825ig9.A00) == null || (activityA07 = AbstractC44812L6r.A07(context3)) == null) {
                    return null;
                }
                ((MX2) AbstractC272018e.A07(context3, 131451)).A00(activityA07, new C49803Nzg(c36624HaZ, interfaceC44543KyP4), C0RG.A00);
                return null;
            case 19982:
                Object objA0214 = c44871L9k.A02(0);
                C24750yX.A0K(objA0214, "null cannot be cast to non-null type kotlin.String");
                String str10 = (String) objA0214;
                List list7 = c44871L9k.A00;
                String str11 = (String) list7.get(1);
                String str12 = (String) list7.get(2);
                String str13 = (String) list7.get(3);
                String str14 = (String) list7.get(4);
                list7.get(5);
                C118825ig c118825ig10 = c36624HaZ.A03;
                if (c118825ig10 == null || (context2 = c118825ig10.A00) == null) {
                    return null;
                }
                NDl nDl = (NDl) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 131711);
                if (str13 == null) {
                    str13 = "com.bloks.www.consent.flow.action";
                }
                C24750yX.A0G(str10, 1);
                C273418w.A0E(nDl.A02).execute(new RunnableC50188OFw(context2, nDl, str10, str11, str12, str14, str13));
                return null;
            case 19985:
                InterfaceC44543KyP interfaceC44543KyP5 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP5);
                Object objA0215 = c44871L9k.A02(1);
                C24750yX.A0K(objA0215, "null cannot be cast to non-null type kotlin.String");
                Object objA0216 = c44871L9k.A02(2);
                C24750yX.A0K(objA0216, "null cannot be cast to non-null type kotlin.String");
                return A21(c36624HaZ, (String) objA0216, interfaceC44543KyP5, (String) objA0215);
            case 19992:
                return A26(c44871L9k);
            case 19997:
                C118825ig c118825ig11 = c36624HaZ.A03;
                if (c118825ig11 == null || (context = c118825ig11.A00) == null) {
                    context = HY0.A00().A00;
                    C24750yX.A0C(context);
                }
                String str15 = ((AbstractC08530Ft.A00(context, "android.permission.READ_CONTACTS") == 0 || AbstractC08530Ft.A00(context, "android.permission.WRITE_CONTACTS") == 0) ? EnumC46593MHb.GRANTED : EnumC46593MHb.DENIED).name;
                C24750yX.A0B(str15);
                return AbstractC93754aD.A0t(str15);
            case 20012:
                AbstractC48704NLq abstractC48704NLq = (AbstractC48704NLq) C272118f.A01(131703);
                abstractC48704NLq.A03().markerPoint(abstractC48704NLq.A00, C118925iq.A00(abstractC48704NLq.A01, "chain_interstitial_bloks_action", false, false));
                NLf nLf = (NLf) C272118f.A01(131685);
                FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
                C24750yX.A0G(fbUserSessionA00, 2);
                Object objA0217 = c44871L9k.A02(1);
                C24750yX.A0K(objA0217, "null cannot be cast to non-null type kotlin.String");
                String str16 = (String) objA0217;
                C118825ig c118825ig12 = c36624HaZ.A03;
                NLf.A01(c118825ig12 != null ? c118825ig12.A00 : null, fbUserSessionA00, nLf, str16, new C22688Apo(17, c44871L9k, c36624HaZ));
                return null;
            case 20015:
                C272118f.A01(115641);
                C118825ig c118825ig13 = (C118825ig) AbstractC44810L6p.A0e(c44871L9k, 0);
                if (c118825ig13 != null) {
                    Object obj5 = c118825ig13.A01.get(R.id._name_removed__res_0x7f0b1260);
                    if (!C40214J5c.class.isInstance(obj5)) {
                        obj5 = null;
                    }
                    c40214J5c = (C40214J5c) obj5;
                } else {
                    c40214J5c = null;
                }
                if (c40214J5c != null) {
                    return A0q(c40214J5c, c44871L9k);
                }
                return null;
            case 20029:
                C272118f.A01(115641);
                C118825ig c118825ig14 = (C118825ig) AbstractC44810L6p.A0e(c44871L9k, 0);
                if (c118825ig14 != null) {
                    Object obj6 = c118825ig14.A01.get(R.id._name_removed__res_0x7f0b1260);
                    if (!C40214J5c.class.isInstance(obj6)) {
                        obj6 = null;
                    }
                    c40214J5c2 = (C40214J5c) obj6;
                } else {
                    c40214J5c2 = null;
                }
                if (c40214J5c2 != null) {
                    try {
                        C273418w.A0G(c40214J5c2.A03);
                        J62 j62 = c40214J5c2.A04;
                        C24750yX.A0G(j62, 1);
                        List list8 = c44871L9k.A00;
                        String str17 = (String) A2K(list8, 1);
                        String str18 = (String) A2K(list8, 2);
                        AbstractC93754aD.A1N(str17, str18, 1);
                        try {
                            QuickPromotionDefinition quickPromotionDefinition = j62.A03;
                            if (str17.equals(quickPromotionDefinition._promotionId)) {
                                EnumC46617MHz enumC46617MHzA00 = AbstractC47342MgW.A00(str18);
                                if (enumC46617MHzA00 == null) {
                                    throw new JSONException(AbstractC10760Rg.A0Z("Invalid action type ", str18));
                                }
                                C124825uC c124825uC = (C124825uC) AbstractC29061Hl.A06(j62.A00, 98887);
                                EnumC124815uB enumC124815uB = enumC46617MHzA00.qpActionEventEnum;
                                C24750yX.A0G(enumC124815uB, 1);
                                c124825uC.A04(enumC124815uB, quickPromotionDefinition._promotionId);
                                InterfaceC50471OUi interfaceC50471OUi = j62.A04;
                                if (interfaceC50471OUi != null) {
                                    interfaceC50471OUi.BnQ(enumC46617MHzA00);
                                }
                                C273418w.A0G(j62.A02);
                            }
                        } catch (Exception e) {
                            C273418w.A06(j62.A01).softReport("QPBloksActionHandlerImpl", "Error processing bloks record action", e);
                        }
                        objA0u = C0Es.A00;
                    } catch (Throwable th) {
                        objA0u = AbstractC22352AkD.A0u(th);
                    }
                    Throwable thA00 = C0AW.A00(objA0u);
                    if (thA00 != null) {
                        C273418w.A06(c40214J5c2.A02).softReport("QPBloksClickListenerImpl", "Error processing record event", thA00);
                        return null;
                    }
                }
                return null;
            case 20030:
                C272118f.A01(115640);
                Object objA0218 = c44871L9k.A02(0);
                C24750yX.A0K(objA0218, "null cannot be cast to non-null type kotlin.String");
                String str19 = (String) objA0218;
                Object objA012 = c44871L9k.A01();
                C24750yX.A0K(objA012, "null cannot be cast to non-null type kotlin.String");
                String str20 = (String) objA012;
                Object objA0219 = c44871L9k.A02(2);
                C24750yX.A0K(objA0219, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue = ((Number) objA0219).intValue();
                C118825ig c118825ig15 = c36624HaZ.A03;
                if (c118825ig15 != null) {
                    return A2I(str20, str19, iIntValue, c118825ig15);
                }
                throw AnonymousClass001.A0P("Unexpected null bloksContext");
            case 20042:
                C44894LAn c44894LAn = (C44894LAn) C272118f.A01(131267);
                Object obj7 = c44871L9k.A00.get(2);
                if (obj7 == null) {
                    C24750yX.A0K(obj7, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
                    throw C0RU.createAndThrow();
                }
                AbstractMap abstractMap = (AbstractMap) obj7;
                objA00 = c44871L9k.A00();
                str = "null cannot be cast to non-null type kotlin.Number";
                if (objA00 != null) {
                    int iIntValue2 = ((Number) objA00).intValue();
                    objA00 = c44871L9k.A01();
                    if (objA00 != null) {
                        int iIntValue3 = ((Number) objA00).intValue();
                        Set<Map.Entry> setEntrySet = abstractMap.entrySet();
                        if (setEntrySet.isEmpty()) {
                            return null;
                        }
                        MarkerEditor markerEditorWithMarker = ((QuickPerformanceLogger) c44894LAn.A00.get()).withMarker(iIntValue2, iIntValue3);
                        for (Map.Entry entry : setEntrySet) {
                            Object value = entry.getValue();
                            if (value instanceof Integer) {
                                markerEditorWithMarker.annotate((String) entry.getKey(), ((Number) value).intValue());
                            } else if (value instanceof Long) {
                                markerEditorWithMarker.annotate(AnonymousClass001.A0j(entry), AnonymousClass001.A07(value));
                            } else {
                                if (value instanceof Double) {
                                    strA0j = AnonymousClass001.A0j(entry);
                                    dDoubleValue = ((Number) value).doubleValue();
                                } else if (value instanceof Float) {
                                    strA0j = AnonymousClass001.A0j(entry);
                                    dDoubleValue = C18N.A00(value);
                                } else {
                                    boolean z = value instanceof Boolean;
                                    String str21 = (String) entry.getKey();
                                    if (z) {
                                        markerEditorWithMarker.annotate(str21, ((Boolean) value).booleanValue());
                                    } else {
                                        markerEditorWithMarker.annotate(str21, LDT.A00(value));
                                    }
                                }
                                markerEditorWithMarker.annotate(strA0j, dDoubleValue);
                            }
                        }
                        markerEditorWithMarker.markerEditingCompleted();
                        return null;
                    }
                }
                break;
            case 20044:
                C44894LAn c44894LAn2 = (C44894LAn) C272118f.A01(131267);
                Object objA0220 = c44871L9k.A02(0);
                C24750yX.A0K(objA0220, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue4 = ((Number) objA0220).intValue();
                Object objA0221 = c44871L9k.A02(1);
                C24750yX.A0K(objA0221, "null cannot be cast to non-null type kotlin.Number");
                ((QuickPerformanceLogger) c44894LAn2.A00.get()).markerDrop(iIntValue4, ((Number) objA0221).intValue());
                return null;
            case 20049:
                C44894LAn c44894LAn3 = (C44894LAn) C272118f.A01(131267);
                objA00 = c44871L9k.A00();
                str = "null cannot be cast to non-null type kotlin.Number";
                if (objA00 != null) {
                    int iIntValue5 = ((Number) objA00).intValue();
                    objA00 = c44871L9k.A01();
                    if (objA00 != null) {
                        int iIntValue6 = ((Number) objA00).intValue();
                        List list9 = c44871L9k.A00;
                        String str22 = (String) list9.get(2);
                        HTZ htz3 = (HTZ) list9.get(3);
                        String strA0E = htz3.A0E();
                        InterfaceC44543KyP interfaceC44543KyPA0A = htz3.A0A();
                        if (interfaceC44543KyPA0A == null) {
                            ((QuickPerformanceLogger) c44894LAn3.A00.get()).markerPoint(iIntValue5, iIntValue6, str22, strA0E);
                            return null;
                        }
                        Object objA004 = AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyPA0A);
                        if (objA004 instanceof Number) {
                            long jA07 = AnonymousClass001.A07(objA004);
                            if (jA07 > 0) {
                                C18N.A0W(c44894LAn3.A00).markerPoint(iIntValue5, iIntValue6, str22, strA0E, jA07, TimeUnit.MILLISECONDS);
                                return null;
                            }
                        }
                        return null;
                    }
                }
                break;
            default:
                return A2D(c44871L9k, c36624HaZ, i);
        }
        C24750yX.A0K(objA00, str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:331:0x00e5 A[Catch: Exception -> 0x01a6, TryCatch #1 {Exception -> 0x01a6, blocks: (B:305:0x0045, B:307:0x0053, B:343:0x0124, B:309:0x005c, B:311:0x0090, B:313:0x009a, B:315:0x00a1, B:317:0x00ab, B:318:0x00b7, B:326:0x00c9, B:331:0x00e5, B:333:0x00ed, B:338:0x00fa, B:341:0x0111, B:342:0x0115, B:339:0x0100, B:340:0x010c, B:344:0x0125, B:346:0x012d, B:348:0x0133, B:350:0x013e, B:352:0x0147, B:354:0x014d, B:356:0x0155, B:358:0x0161, B:360:0x0180, B:323:0x00c2, B:327:0x00d1, B:328:0x00dc), top: B:553:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0161 A[Catch: Exception -> 0x01a6, TryCatch #1 {Exception -> 0x01a6, blocks: (B:305:0x0045, B:307:0x0053, B:343:0x0124, B:309:0x005c, B:311:0x0090, B:313:0x009a, B:315:0x00a1, B:317:0x00ab, B:318:0x00b7, B:326:0x00c9, B:331:0x00e5, B:333:0x00ed, B:338:0x00fa, B:341:0x0111, B:342:0x0115, B:339:0x0100, B:340:0x010c, B:344:0x0125, B:346:0x012d, B:348:0x0133, B:350:0x013e, B:352:0x0147, B:354:0x014d, B:356:0x0155, B:358:0x0161, B:360:0x0180, B:323:0x00c2, B:327:0x00d1, B:328:0x00dc), top: B:553:0x0045 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1m(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) throws MLQ, NumberFormatException {
        Context context;
        C6WE c6we;
        ImmutableList immutableListA02;
        String strValueOf;
        CurrencyAmount currencyAmount;
        LBG lbg;
        String str;
        String str2;
        C36595Ha6 c36595Ha6;
        C0X0 c0x0BH4;
        Integer numValueOf;
        int iA08;
        int iA082;
        int iA083;
        AbstractC44974LEz c46051Loe;
        Bitmap bitmapDecodeFile;
        switch (i) {
            case 19203:
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
                String path = C0C4.A04((String) objA02).getPath();
                if (path == null || (bitmapDecodeFile = BitmapFactory.decodeFile(path)) == null) {
                    return null;
                }
                int height = bitmapDecodeFile.getHeight();
                int width = bitmapDecodeFile.getWidth();
                HashMap mapA0w = AnonymousClass001.A0w();
                AnonymousClass001.A1E("HEIGHT", mapA0w, height);
                AnonymousClass001.A1E("WIDTH", mapA0w, width);
                return mapA0w;
            case 19211:
                Object objA022 = c44871L9k.A02(0);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                if (((C22873At5) HYL.A06((HTZ) objA022, A0A(c36624HaZ, c44871L9k, 1))) != null) {
                    C24750yX.A0C(HY0.A00().A00);
                    if (C2IO.A03()) {
                        return AbstractC36841HeB.A00(AbstractC41124JcZ.A01(r1, r2.A02.A04));
                    }
                    throw AnonymousClass001.A0T("Cannot getScroll off the main thread!");
                }
                return null;
            case 19216:
                try {
                    String str3 = (String) c44871L9k.A02(0);
                    Object objA01 = c44871L9k.A01();
                    if (objA01 == null) {
                        C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
                        throw C0RU.createAndThrow();
                    }
                    List list = (List) c44871L9k.A02(2);
                    String str4 = (String) c44871L9k.A02(3);
                    String str5 = (String) c44871L9k.A02(4);
                    C55212dS c55212dS = new C55212dS(str5, ByteBuffer.wrap(Base64.decode(str3, 0)));
                    int[] iArrA18 = AbstractC12100Xa.A18((List) objA01);
                    C24750yX.A0G(str4, 0);
                    HashMap map = c55212dS.A02;
                    if (map.containsKey(str4)) {
                        numValueOf = (Integer) map.get(str4);
                        AbstractC44974LEz c46053Log = null;
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            for (int length = iArrA18.length - 1; length > 0; length -= 2) {
                                int i2 = iArrA18[length];
                                int i3 = iArrA18[length - 1];
                                if (i3 == 0) {
                                    c46051Loe = new C46051Loe(c46053Log, i2);
                                } else if (i3 == 1) {
                                    c46051Loe = new C44973LEy(c46053Log, c55212dS.A00.B2m(i2), i2);
                                } else {
                                    if (i3 != 2) {
                                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0i("Token type '", "' is unknown.", iArrA18[length - 1]));
                                    }
                                    c46051Loe = new C46052Lof(c46053Log, i2);
                                }
                                c46053Log = c46051Loe;
                            }
                            C679637x c679637xA0C = c55212dS.A01.A0C(iIntValue);
                            if (c679637xA0C == null || (iA083 = c679637xA0C.A08(4)) == 0 || c679637xA0C.A01.get(iA083 + c679637xA0C.A00) == 0) {
                                if (c46053Log != null) {
                                }
                                if (c679637xA0C != null && (iA08 = c679637xA0C.A08(34)) != 0) {
                                    c679637xA0C.A0B(iA08 + c679637xA0C.A00);
                                    iA082 = c679637xA0C.A08(34);
                                    if (iA082 != 0) {
                                        String strA0B = c679637xA0C.A0B(iA082 + c679637xA0C.A00);
                                        String[] strArr = (String[]) new C03L("_").A04(str5, 0).toArray(new String[0]);
                                        String str6 = strArr[0];
                                        if (strArr.length <= 1) {
                                            return A2F(c44871L9k, strA0B, str6, list);
                                        }
                                        Locale locale = new Locale(str6, strArr[1]);
                                        String[] strArr2 = (String[]) list.toArray(new String[0]);
                                        Object[] objArrCopyOf = Arrays.copyOf(strArr2, strArr2.length);
                                        String str7 = String.format(locale, strA0B, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                                        C24750yX.A0C(str7);
                                        return str7;
                                    }
                                }
                            } else {
                                c46053Log = new C46053Log(c46053Log, 0);
                            }
                            c679637xA0C = c46053Log.A01(c679637xA0C);
                            if (c679637xA0C != null) {
                                c679637xA0C.A0B(iA08 + c679637xA0C.A00);
                                iA082 = c679637xA0C.A08(34);
                                if (iA082 != 0) {
                                }
                            }
                        }
                    } else {
                        C55222dT c55222dT = c55212dS.A01;
                        int iA084 = c55222dT.A08(24);
                        if (iA084 != 0) {
                            int iA0A = c55222dT.A0A(iA084);
                            int i4 = 0;
                            while (true) {
                                if (i4 < iA0A) {
                                    int i5 = (i4 + iA0A) / 2;
                                    int iA085 = c55222dT.A08(24);
                                    int iCompareTo = (iA085 != 0 ? c55222dT.A0B(c55222dT.A09(iA085) + (i5 * 4)) : null).compareTo(str4);
                                    if (iCompareTo == 0) {
                                        if (i5 >= 0) {
                                            numValueOf = Integer.valueOf(i5);
                                            map.put(str4, numValueOf);
                                        }
                                    } else if (iCompareTo < 0) {
                                        i4 = i5 + 1;
                                    } else {
                                        iA0A = i5;
                                    }
                                }
                            }
                        }
                        C18960nH.A0O("LanguagePackReader", "Unable to find hashKey (%s)", str4);
                        numValueOf = (Integer) map.get(str4);
                        AbstractC44974LEz c46053Log2 = null;
                        if (numValueOf != null) {
                        }
                    }
                    return null;
                } catch (Exception e) {
                    Object objA023 = c44871L9k.A02(0);
                    C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.String");
                    String strA14 = AbstractC10760Rg.A14("Error when evaluating ", A2O(c44871L9k, 4), " fbt {", A2O(c44871L9k, 3), "} (", (String) objA023, ')');
                    C24750yX.A0G(strA14, 1);
                    throw new MLQ(strA14, e);
                }
            case 19544:
                HTZ htz = (HTZ) c44871L9k.A02(0);
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig == null) {
                    throw AnonymousClass001.A0O();
                }
                C36979HgT c36979HgT = (C36979HgT) AbstractC22353AkE.A0s(htz, c118825ig);
                InterfaceC76573fZ interfaceC76573fZ = c36979HgT.A00;
                if (interfaceC76573fZ == null) {
                    c36979HgT.A01.A04 = true;
                } else {
                    interfaceC76573fZ.ChI();
                }
                return C0Es.A00;
            case 19545:
                HTZ htz2 = (HTZ) c44871L9k.A02(0);
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C36979HgT c36979HgT2 = (C36979HgT) AbstractC22353AkE.A0s(htz2, c118825ig2);
                Object objA012 = c44871L9k.A01();
                C24750yX.A0K(objA012, "null cannot be cast to non-null type kotlin.Number");
                float fA00 = C18N.A00(objA012);
                InterfaceC76573fZ interfaceC76573fZ2 = c36979HgT2.A00;
                if (interfaceC76573fZ2 == null) {
                    c36979HgT2.A01.A00 = fA00;
                } else {
                    interfaceC76573fZ2.Cue(fA00);
                }
                return C0Es.A00;
            case 19546:
                HTZ htz3 = (HTZ) c44871L9k.A02(0);
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 == null) {
                    throw AnonymousClass001.A0O();
                }
                C36979HgT c36979HgT3 = (C36979HgT) AbstractC22353AkE.A0s(htz3, c118825ig3);
                InterfaceC76573fZ interfaceC76573fZ3 = c36979HgT3.A00;
                if (interfaceC76573fZ3 == null) {
                    c36979HgT3.A01.A04 = false;
                } else {
                    interfaceC76573fZ3.stop();
                }
                return C0Es.A00;
            case 19587:
                C1MV c1mv = (C1MV) C272118f.A01(66303);
                List list2 = c44871L9k.A00;
                String str8 = (String) list2.get(0);
                String str9 = (String) list2.get(1);
                Map map2 = (Map) list2.get(2);
                if (str8 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C63082tI c63082tIA02 = C1MV.A02(c1mv, C0RG.A00, str9, str8, false);
                C24750yX.A0C(c63082tIA02);
                if (c63082tIA02.A0F()) {
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C06T c06tA07 = c63082tIA02.A07();
                            String strA00 = LDT.A00(key);
                            if (value == null) {
                                value = null;
                            } else if (value instanceof Map) {
                                LDT.A05(c06tA07.A0D(strA00), (Map) value);
                            } else {
                                if (!(value instanceof String)) {
                                    if (value instanceof List) {
                                        LDT.A04(c06tA07.A0C(strA00), (List) value);
                                    } else if (!(value instanceof Number)) {
                                        if (!(value instanceof Boolean)) {
                                            C18960nH.A02(LDT.class, StringFormatUtil.formatStrLocaleSafe("Couldn't handle %s %s", value.getClass(), value));
                                        }
                                    }
                                }
                                value = value.toString();
                            }
                            C06T.A00(c06tA07, value, strA00);
                        }
                    }
                    c63082tIA02.A09();
                }
                return null;
            case 19613:
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 != null) {
                    InterfaceC44485KxR interfaceC44485KxRA05 = HYL.A05(c118825ig4, "media_store");
                    if (!(interfaceC44485KxRA05 instanceof C36595Ha6) || (c36595Ha6 = (C36595Ha6) interfaceC44485KxRA05) == null) {
                        AbstractC36971HgL.A02(AbstractC56223RyW.A00(109), "Failed to load albums: MediaStore data module is not found.");
                        return null;
                    }
                    Object objA00 = c44871L9k.A00();
                    AbstractC44810L6p.A1J(objA00);
                    c36595Ha6.A02.execute(new RunnableC43045KVt(c36595Ha6, c118825ig4, AbstractC22356AkH.A0w(objA00)));
                    return null;
                }
                return null;
            case 19616:
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 != null) {
                    return A1B(c118825ig5, c44871L9k);
                }
                return null;
            case 19642:
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 != null) {
                    return A0x(c118825ig6, c36624HaZ, c44871L9k);
                }
                throw AnonymousClass001.A0O();
            case 19643:
                return A2W(c36624HaZ, c44871L9k);
            case 19720:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue = ((Number) objA024).longValue();
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(2)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                C29969E3k c29969E3k = new C29969E3k(18, interfaceC44543KyP, c36624HaZ);
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                Context context2 = abstractC36523HXaA01.A00;
                FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
                C273418w c273418wA00 = C273318u.A00(82683);
                Object obj = C273318u.A01(context2, 66203).A00.get();
                if (abstractC36523HXaA01 instanceof LD7) {
                    AbstractC42681u7.A02(null, null, new C29033Dlv(obj, c36624HaZ, c273418wA00, c29969E3k, fbUserSessionA00, abstractC36523HXaA01, null, 0, jLongValue), LifecycleOwnerKt.getLifecycleScope(((LD7) abstractC36523HXaA01).A01), 3);
                    return null;
                }
                return null;
            case 19729:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                Context context3 = abstractC36523HXaA012.A00;
                List list3 = c44871L9k.A00;
                Object obj2 = list3.get(0);
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
                String str10 = (String) obj2;
                Object obj3 = list3.get(1);
                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.String");
                String str11 = (String) obj3;
                Object obj4 = list3.get(2);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.String");
                String str12 = (String) obj4;
                ThreadKey threadKeyA09 = ThreadKey.A09(Long.parseLong(str11));
                if (!(abstractC36523HXaA012 instanceof LD7)) {
                    FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context3, FbFragmentActivity.class);
                    if (fragmentActivity != null) {
                        c0x0BH4 = fragmentActivity.BH4();
                    }
                    return null;
                }
                c0x0BH4 = ((LD7) abstractC36523HXaA012).A02;
                C273418w c273418wA01 = C273318u.A01(context3, 65790);
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context3);
                HKG hkg = new HKG(context3, fbUserSessionA0M, threadKeyA09, c0x0BH4, c273418wA01, str11, str12, 0);
                ScheduledExecutorService scheduledExecutorServiceA10 = AbstractC44810L6p.A10(16431);
                Executor executorA17 = ECI.A17();
                C273418w c273418wA012 = C273318u.A01(context3, 66826);
                C2BK c2bk = (C2BK) AbstractC29061Hl.A06(fbUserSessionA0M, 66825);
                C2BW c2bw = (C2BW) AbstractC29061Hl.A06(fbUserSessionA0M, 69180);
                C1CP c1cp = new C1CP();
                EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                c1cp.A01(enumC27841Bf, str10);
                User user = new User(c1cp);
                UserKey userKey = new UserKey(enumC27841Bf, str10);
                C180828f0 c180828f0A00 = c2bk.A00(c2bw.A00(c2bw.A01(new C49573Nqo(user))));
                C2BT c2btA00 = ((C2BR) C273418w.A0D(c273418wA012)).A00(context3, fbUserSessionA0M, userKey);
                c2btA00.A01 = c180828f0A00;
                C1E6.A0E(L9u.A00(hkg, user, 3), C1E6.A08(c2btA00.A00(), scheduledExecutorServiceA10, TimeUnit.SECONDS, 5L), executorA17);
                return null;
            case 19732:
                ((C49Y) C27791Ba.A00(AbstractC44953LDy.A01(c36624HaZ).A00, 65619).A00.get()).Cus("msgr_interop_nux_dismiss");
                return null;
            case 19738:
            case 20127:
            case 22051:
                return null;
            case 19761:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                long j = Long.parseLong(String.valueOf(c44871L9k.A00.get(0)));
                boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(1));
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) c44871L9k.A02(2)).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A02(3)).A00;
                C24750yX.A0C(interfaceC44543KyP3);
                ((C32844FdC) C273318u.A05(abstractC36523HXaA013.A00, 100137)).A00(new C49589Nr4(c36624HaZ, interfaceC44543KyP2, interfaceC44543KyP3, zA01), j);
                return null;
            case 19762:
                AbstractC36523HXa abstractC36523HXaA014 = AbstractC44953LDy.A01(c36624HaZ);
                Object obj5 = c44871L9k.A00.get(0);
                C24750yX.A0C(obj5);
                HTZ htz4 = (HTZ) obj5;
                long j2 = htz4.getLong(40, -1L);
                if (j2 >= 0) {
                    return A0i(abstractC36523HXaA014, c36624HaZ, htz4, j2);
                }
                return null;
            case 19763:
                AbstractC44953LDy.A01(c36624HaZ);
                AbstractC272018e.A05(100149);
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 == null) {
                    throw AnonymousClass001.A0P("[BkActionFetchReportingSessionParticipants] Bloks cannot access MSYS data unless explicitly permitted.");
                }
                return A0w(c118825ig7, c36624HaZ, c44871L9k);
            case 19765:
                C118825ig c118825ig8 = c36624HaZ.A03;
                return c118825ig8 != null ? A0v(c118825ig8, c36624HaZ, c44871L9k) : A1G(c36624HaZ);
            case 19766:
                AbstractC36523HXa abstractC36523HXaA015 = AbstractC44953LDy.A01(c36624HaZ);
                C03G c03g = new C03G();
                if (abstractC36523HXaA015 instanceof LD7) {
                    return A0l(abstractC36523HXaA015, c36624HaZ, c44871L9k, c03g);
                }
                return null;
            case 19767:
                C118825ig c118825ig9 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig9, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                Object obj6 = c44871L9k.A00.get(0);
                C24750yX.A0C(obj6);
                HTZ htz5 = (HTZ) obj6;
                String string = htz5.getString(38);
                return A1J(c36624HaZ, c118825ig9, string != null ? string : "", htz5);
            case 19770:
                FbUserSession fbUserSessionA002 = AbstractC44953LDy.A00(c36624HaZ);
                AbstractC44953LDy.A01(c36624HaZ);
                AbstractC272018e.A05(100149);
                String str13 = (String) c44871L9k.A02(0);
                Object objA025 = c44871L9k.A02(1);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue2 = ((Number) objA025).longValue();
                List list4 = c44871L9k.A00;
                C48039MsZ c48039MsZ = new C48039MsZ(c36624HaZ, LDQ.A01(list4.get(2)), LDQ.A01(list4.get(3)));
                C24750yX.A0G(fbUserSessionA002, 0);
                C24750yX.A0G(str13, 1);
                C46265LvH c46265LvH = new C46265LvH((C4GJ) C1C7.A02(null, fbUserSessionA002, 16585));
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46265LvH.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new Ns7(c46265LvH, mailboxFutureImpl, str13, 4, jLongValue2))) {
                    mailboxFutureImpl.cancel(false);
                }
                L8H.A00(mailboxFutureImpl, c48039MsZ, 10);
                return null;
            case 19772:
                AbstractC36523HXa abstractC36523HXaA016 = AbstractC44953LDy.A01(c36624HaZ);
                GQ8 gq8 = (GQ8) AbstractC272018e.A05(100149);
                C273418w c273418wA002 = C273318u.A00(68401);
                HTZ htz6 = (HTZ) c44871L9k.A02(0);
                String strA0F = htz6.A0F();
                if (strA0F != null) {
                    return A0h(abstractC36523HXaA016, c273418wA002, gq8, c36624HaZ, htz6, strA0F);
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 19773:
                AbstractC44953LDy.A01(c36624HaZ);
                AbstractC272018e.A05(100149);
                HTZ htz7 = (HTZ) c44871L9k.A02(0);
                String strA0I = htz7.A0I();
                if (strA0I != null) {
                    return A1K(c36624HaZ, htz7, strA0I);
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 19780:
                C118825ig c118825ig10 = c36624HaZ.A03;
                if (c118825ig10 == null) {
                    throw AnonymousClass001.A0O();
                }
                K3P k3p = new K3P(null, null, OQV.A00, true);
                C36687Hba c36687Hba = C36687Hba.A03;
                Context context4 = c118825ig10.A00;
                C24750yX.A0C(context4);
                c36687Hba.A04(context4, new C41737Jmi(false, true), k3p, c118825ig10);
                return null;
            case 19795:
                return BloksOpenURLImplementation.A00(c36624HaZ, c44871L9k);
            case 19871:
                return A1c(c36624HaZ, c44871L9k);
            case 19876:
                AbstractC36523HXa abstractC36523HXaA017 = AbstractC44953LDy.A01(c36624HaZ);
                C118825ig c118825ig11 = c36624HaZ.A03;
                if (c118825ig11 != null) {
                    return A11(c118825ig11, c36624HaZ, c44871L9k, abstractC36523HXaA017);
                }
                return null;
            case 19877:
                Context context5 = AbstractC44953LDy.A01(c36624HaZ).A00;
                C118825ig c118825ig12 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig12, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                Object objA013 = c44871L9k.A01();
                C24750yX.A0K(objA013, "null cannot be cast to non-null type kotlin.String");
                Object objA026 = c44871L9k.A02(2);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.String");
                Object objA027 = c44871L9k.A02(3);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.String");
                Object objA028 = c44871L9k.A02(4);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.String");
                Object objA029 = c44871L9k.A02(5);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.String");
                Object objA0210 = c44871L9k.A02(6);
                C24750yX.A0K(objA0210, "null cannot be cast to non-null type kotlin.String");
                Object objA0211 = c44871L9k.A02(7);
                C24750yX.A0K(objA0211, "null cannot be cast to non-null type kotlin.String");
                Object objA0212 = c44871L9k.A02(8);
                C24750yX.A0K(objA0212, "null cannot be cast to non-null type kotlin.String");
                InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A02(9)).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                InterfaceC44543KyP interfaceC44543KyP5 = ((LDQ) c44871L9k.A02(10)).A00;
                C24750yX.A0C(interfaceC44543KyP5);
                C1E6.A0E(new O54(7, c36624HaZ, interfaceC44543KyP5, interfaceC44543KyP4, c118825ig12), AbstractC47322MgA.A00(context5, AbstractC44953LDy.A00(c36624HaZ), (NjN) C272118f.A01(132068), new C48200Mvp(null, null, null, null, (String) objA029, (String) objA013, null, null, (String) objA026, Integer.parseInt((String) objA027), Integer.parseInt((String) objA028), false), (String) objA0210, ((FbUserSessionImpl) AbstractC44953LDy.A00(c36624HaZ)).A00, (String) objA0211, (String) objA0212), AbstractC93734aB.A1F(16434));
                return null;
            case 19879:
                Context context6 = AbstractC44953LDy.A01(c36624HaZ).A00;
                List list5 = c44871L9k.A00;
                Object obj7 = list5.get(1);
                C24750yX.A0K(obj7, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue3 = ((Number) obj7).longValue();
                String str14 = (String) list5.get(2);
                Intent intent = new Intent("BROADCAST_PAYMENT_STATUS_CHANGE");
                intent.putExtra("transactionId", jLongValue3);
                intent.putExtra("sessionId", str14);
                C24750yX.A0G(context6, 1);
                ((C49Y) C28231Dh.A01(context6, 65619)).Cur(intent);
                return null;
            case 19898:
                Object obj8 = c44871L9k.A00.get(0);
                C24750yX.A0C(obj8);
                return ((C48276MyT) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 131732)).A00((String) obj8, "recipient_name");
            case 19904:
                C118825ig c118825ig13 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig13, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                context = c118825ig13.A00;
                C24750yX.A0C(context);
                c6we = (C6WE) AbstractC272018e.A07(context, 67084);
                Object obj9 = c44871L9k.A00.get(1);
                C24750yX.A0C(obj9);
                List listSingletonList = Collections.singletonList(obj9);
                C24750yX.A0C(listSingletonList);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                FbUserSession fbUserSession = C19p.A07;
                immutableListA02 = c6we.A02(C1BN.A06(interfaceC90234Iy), listSingletonList);
                C272118f.A01(32774);
                strValueOf = String.valueOf(AbstractC09130Jc.A00());
                Parcelable.Creator creator = CurrencyAmount.CREATOR;
                currencyAmount = new CurrencyAmount("USD", AbstractC47510MjW.A00);
                lbg = LBG.A0N;
                str = LBH.A01.mValue;
                str2 = "REQUEST";
                AbstractC10200Or.A09(context, c6we.A01(context, currencyAmount, C6WE.A00(TriState.UNSET, currencyAmount, lbg, ImmutableList.m411of((Object) str2), strValueOf, str, null, false), immutableListA02, null));
                return null;
            case 19905:
                C118825ig c118825ig14 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig14, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                context = c118825ig14.A00;
                C24750yX.A0C(context);
                c6we = (C6WE) AbstractC272018e.A07(context, 67084);
                Object obj10 = c44871L9k.A00.get(1);
                C24750yX.A0C(obj10);
                List listSingletonList2 = Collections.singletonList(obj10);
                C24750yX.A0C(listSingletonList2);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                immutableListA02 = c6we.A02(C1BN.A06(interfaceC90234Iy2), listSingletonList2);
                C272118f.A01(32774);
                strValueOf = String.valueOf(AbstractC09130Jc.A00());
                Parcelable.Creator creator2 = CurrencyAmount.CREATOR;
                currencyAmount = new CurrencyAmount("USD", AbstractC47510MjW.A00);
                lbg = LBG.A0N;
                str = LBH.A01.mValue;
                str2 = "SEND";
                AbstractC10200Or.A09(context, c6we.A01(context, currencyAmount, C6WE.A00(TriState.UNSET, currencyAmount, lbg, ImmutableList.m411of((Object) str2), strValueOf, str, null, false), immutableListA02, null));
                return null;
            case 19907:
                C118825ig c118825ig15 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig15, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                Context context7 = c118825ig15.A00;
                C24750yX.A0C(context7);
                AbstractC10200Or.A09(context7, new Intent(context7, (Class<?>) PaymentsPreferenceActivity.class));
                return null;
            case 20284:
                HTZ htz8 = (HTZ) c44871L9k.A00.get(0);
                if (htz8 != null && htz8.A05 == 13335) {
                    HTZ htzB0l = htz8.B0l(44);
                    return htzB0l != null ? JGC.A00(htzB0l).toString() : htz8.A0I();
                }
                return null;
            default:
                return A1l(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:309:0x0066, code lost:
    
        if (p000X.AbstractC36699Hbm.A00(r28).A09.containsKey(p000X.LDS.A01(r10, r5, r8, r4 == true ? 1 : 0)) != false) goto L310;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x07ed A[PHI: r1
      0x07ed: PHI (r1v10 boolean) = (r1v9 boolean), (r1v12 boolean) binds: [B:528:0x07dd, B:535:0x07eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:569:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1n(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        Object objBGH;
        CharSequence charSequenceA01;
        Context context;
        HYP hypA04;
        InterfaceC44379Kvh c36911HfL;
        AbstractC36908HfI c39376Inx;
        HYP hypA042;
        InterfaceC44379Kvh c36911HfL2;
        AbstractC36908HfI c39376Inx2;
        String line1Number = null;
        switch (i) {
            case 17753:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                List list = c44871L9k.A00;
                HYD hyd = (HYD) list.get(0);
                if (hyd != null) {
                    Pair pairA04 = A04(hyd);
                    list.get(1);
                    HTZ htzA08 = ((HTZ) pairA04.first).A08();
                    if (htzA08 == null) {
                        throw C18N.A0j();
                    }
                    C36687Hba.A03.A04(abstractC36523HXaA01.A00, new C41737Jmi(false, true), new K3Q(pairA04, abstractC36523HXaA01, c36624HaZ, htzA08, A2U(c36624HaZ, (HTZ) pairA04.first, 65), 1), c36624HaZ.A03);
                    return null;
                }
                return line1Number;
            case 17754:
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig != null) {
                    return A0y(c118825ig, c36624HaZ, c44871L9k);
                }
                throw AnonymousClass001.A0O();
            case 17758:
                List list2 = c44871L9k.A00;
                TreeJNI treeJNI = (TreeJNI) list2.get(0);
                String str = (String) list2.get(1);
                if (treeJNI != null) {
                    return treeJNI.getField_UNTYPED(str);
                }
                throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Tried to read field '", str, "' on null tree."));
            case 17759:
                return A1P(c36624HaZ, c44871L9k);
            case 17761:
                String strA00 = AbstractC36964HgE.A00(c44871L9k.A02(1));
                hypA042 = HYL.A04(A0A(c36624HaZ, c44871L9k, 2));
                c36911HfL2 = new C36911HfL(new C36941Hfr(strA00));
                c39376Inx2 = new C39374Inv(strA00);
                hypA042.A0E(c36911HfL2, c39376Inx2);
                return null;
            case 17764:
                C24750yX.A0K(c44871L9k.A00.get(0), "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HYL.A04(A0A(c36624HaZ, c44871L9k, 3)).A0E(new C36915HfP(((HTZ) r3).A04), new C39375Inw(AbstractC36964HgE.A00(c44871L9k.A02(1)), AbstractC36964HgE.A00(c44871L9k.A02(2))));
                return null;
            case 17765:
                Object obj = c44871L9k.A00.get(1);
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.component.base.BloksModel>");
                AbstractC36910HfK.A05(HYL.A04(A0A(c36624HaZ, c44871L9k, 3)), AbstractC36964HgE.A00(c44871L9k.A02(2)), (List) obj);
                return null;
            case 17768:
                String strA002 = AbstractC36964HgE.A00(c44871L9k.A02(0));
                Object obj2 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.component.base.BloksModel>");
                hypA042 = HYL.A04(A0A(c36624HaZ, c44871L9k, 2));
                c36911HfL2 = new C36941Hfr(strA002);
                c39376Inx2 = new C39377Iny(obj2, 2);
                hypA042.A0E(c36911HfL2, c39376Inx2);
                return null;
            case 17769:
                Object obj3 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.component.base.BloksModel>");
                String strA003 = AbstractC36964HgE.A00(c44871L9k.A02(2));
                hypA042 = HYL.A04(A0A(c36624HaZ, c44871L9k, 3));
                c36911HfL2 = new C36911HfL(new C36941Hfr(strA003));
                c39376Inx2 = new C39376Inx(strA003, (List) obj3);
                hypA042.A0E(c36911HfL2, c39376Inx2);
                return null;
            case 17771:
                Object obj4 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.BloksParseResult>");
                String strA004 = AbstractC36964HgE.A00(c44871L9k.A02(2));
                HYP hypA043 = HYL.A04(A0A(c36624HaZ, c44871L9k, 3));
                AbstractC36910HfK.A05(hypA043, strA004, A2T(hypA043, (List) obj4));
                return null;
            case 17773:
                String strA005 = AbstractC36964HgE.A00(c44871L9k.A02(0));
                Object obj5 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.BloksParseResult>");
                hypA04 = HYL.A04(A0A(c36624HaZ, c44871L9k, 2));
                ArrayList arrayListA2T = A2T(hypA04, (List) obj5);
                c36911HfL = new C36941Hfr(strA005);
                c39376Inx = new C39377Iny(arrayListA2T, 2);
                hypA04.A0E(c36911HfL, c39376Inx);
                return null;
            case 17774:
                Object obj6 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.BloksParseResult>");
                String strA006 = AbstractC36964HgE.A00(c44871L9k.A02(2));
                hypA04 = HYL.A04(A0A(c36624HaZ, c44871L9k, 3));
                ArrayList arrayListA2T2 = A2T(hypA04, (List) obj6);
                c36911HfL = new C36911HfL(new C36941Hfr(strA006));
                c39376Inx = new C39376Inx(strA006, arrayListA2T2);
                hypA04.A0E(c36911HfL, c39376Inx);
                return null;
            case 17786:
                C94234b2 c94234b2 = C94234b2.A03;
                long jNow = c94234b2.A00.now();
                long jA00 = C94234b2.A00(c94234b2, jNow);
                if (jA00 != -1) {
                    jNow = jA00;
                }
                return Long.valueOf(jNow);
            case 17787:
                C94234b2 c94234b22 = C94234b2.A03;
                C24750yX.A0C(c94234b22);
                return Long.valueOf(C94234b2.A00(c94234b22, c94234b22.A00.now()));
            case 17791:
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                int iIncrementAndGet = HYY.A00.incrementAndGet();
                LinkedList linkedList = new LinkedList(c36624HaZ.A0D);
                linkedList.add(Integer.valueOf(iIncrementAndGet));
                C118825ig c118825ig2 = c36624HaZ.A03;
                InterfaceC44543KyP interfaceC44543KyP2 = c36624HaZ.A09;
                Map map = c36624HaZ.A0E;
                HYN hyn = c36624HaZ.A04;
                InterfaceC44483KxP interfaceC44483KxP = c36624HaZ.A06;
                Map map2 = c36624HaZ.A0F;
                InterfaceC44380Kvi interfaceC44380Kvi = c36624HaZ.A08;
                String str2 = c36624HaZ.A0B;
                InterfaceC44570Kyq interfaceC44570Kyq = c36624HaZ.A02;
                String str3 = c36624HaZ.A01;
                if (str3 != null) {
                    return AbstractC36680HbT.A00(new C36624HaZ(interfaceC44570Kyq, c118825ig2, (C118825ig) c36624HaZ.A0C.get(), hyn, c36624HaZ.A05, interfaceC44483KxP, c36624HaZ.A07, interfaceC44380Kvi, interfaceC44543KyP2, c36624HaZ.A0A, str2, str3, linkedList, map, map2, c36624HaZ.A0G), C44871L9k.A01, interfaceC44543KyP);
                }
                throw C18N.A0j();
            case 17792:
                List list3 = c44871L9k.A00;
                Object obj7 = list3.get(0);
                if (obj7 == null) {
                    C24750yX.A0K(obj7, "null cannot be cast to non-null type kotlin.String");
                    throw C0RU.createAndThrow();
                }
                String str4 = (String) obj7;
                Object obj8 = list3.get(1);
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC44485KxR interfaceC44485KxRA05 = HYL.A05(c118825ig3, "gs");
                if (interfaceC44485KxRA05 == null || !(interfaceC44485KxRA05 instanceof C36620HaV)) {
                    AbstractC36971HgL.A02("BKBloksActionBloksWriteGlobalConsistencyStoreImpl", "Global State Module not found");
                    return null;
                }
                ((C36620HaV) interfaceC44485KxRA05).A00.A01(str4, obj8);
                if (c36624HaZ.A01 == null) {
                    throw C18N.A0j();
                }
                A2c(C0RG.A01, str4);
                return null;
            case 17799:
                String str5 = (String) c44871L9k.A02(0);
                ?? A01 = AbstractC36841HeB.A01(c44871L9k.A02(1));
                List list4 = c36624HaZ.A0D;
                if (A01 > (list4 != null ? list4.size() : 0)) {
                    throw AnonymousClass001.A0L("Trying to read a scoped client param from an un-scoped environment.");
                }
                C24750yX.A0G(str5, 1);
                Map mapA07 = c36624HaZ.A0E;
                if (mapA07 == null) {
                    if (C2IO.A03()) {
                        C118825ig c118825ig4 = c36624HaZ.A03;
                        if (c118825ig4 == null) {
                            throw AnonymousClass001.A0P("no BloksContext or variables override");
                        }
                        mapA07 = HYL.A04(c118825ig4).A07();
                        C24750yX.A0C(mapA07);
                    } else {
                        mapA07 = C05A.A0E();
                    }
                }
                Integer num = C0RG.A01;
                if (!mapA07.containsKey(LDS.A01(num, str5, list4, A01 == true ? 1 : 0))) {
                    num = C0RG.A00;
                    break;
                }
                return num.intValue() != 0 ? LDS.A00(c36624HaZ, LDS.A01(num, str5, list4, A01 == true ? 1 : 0)) : A01 == 0 ? AbstractC36699Hbm.A02(c36624HaZ, str5, true) : AbstractC44949LDt.A00.A02(c36624HaZ, str5, A01 == true ? 1 : 0);
            case 17804:
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA0i = AbstractC44811L6q.A0i(c44871L9k.A00, 1);
                if (strA0i == null) {
                    throw AnonymousClass001.A0T("Tried to publish a null GraphQL payload to Pando.");
                }
                C36713Hc1 c36713Hc1A00 = HYL.A00(c118825ig5, "gql");
                if (c36713Hc1A00 == null) {
                    throw AnonymousClass001.A0T("Pando GraphQL Module not found");
                }
                PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNIGraphQLConsistency = ((IPandoGraphQLService) c36713Hc1A00.A00.A00()).graphQLConsistency();
                if (pandoGraphQLConsistencyJNIGraphQLConsistency != null) {
                    pandoGraphQLConsistencyJNIGraphQLConsistency.publish(strA0i);
                    return null;
                }
                return line1Number;
            case 17813:
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 == null || (context = c118825ig6.A00) == null) {
                    return C18N.A0g();
                }
                AbstractC47265MfE.A00(context, true);
                return null;
            case 17828:
                InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP3);
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) objA01;
                C44984LFy c44984LFy = (C44984LFy) C272118f.A01(131612);
                AccountManager accountManager = AccountManager.get(HY0.A00().A00);
                Account accountA00 = c44984LFy.A00(str6);
                if (c44984LFy.A01(accountA00 != null ? accountA00.type : null) == null) {
                    AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP3, "", 0);
                    return null;
                }
                String strA03 = c44984LFy.A03(str6);
                if (strA03 != null) {
                    AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP3, strA03, 0);
                    return null;
                }
                Integer num2 = C0RG.A00;
                C24750yX.A0F(accountManager);
                C18P.A1I(num2, accountManager);
                ListenableFuture listenableFutureSubmit = ECH.A0p(c44984LFy.A02).submit(new OHE(5, accountA00, accountManager, c44984LFy, num2));
                C24750yX.A0C(listenableFutureSubmit);
                C1E6.A0E(new O55(c36624HaZ, c44984LFy, interfaceC44543KyP3, str6, 0), listenableFutureSubmit, AbstractC93734aB.A1F(16421));
                return null;
            case 17830:
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
                String str7 = (String) objA02;
                InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A01()).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                C44984LFy c44984LFy2 = (C44984LFy) C272118f.A01(131612);
                AccountManager accountManager2 = AccountManager.get(HY0.A00().A00);
                Account account = new Account(str7, "com.google");
                if (c44984LFy2.A01(account.type) != null) {
                    return A0W(account, accountManager2, c44984LFy2, c36624HaZ, interfaceC44543KyP4, str7);
                }
                AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP4, "", 0);
                return null;
            case 17832:
                String strA02 = ((C59362mL) ((C48310Mz3) AbstractC272018e.A05(132361)).A00.get()).A02();
                return strA02 != null ? strA02 : "";
            case 17835:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                if (c44871L9k.A00.size() != 0) {
                    C44980LFs c44980LFs = new C44980LFs(abstractC36523HXaA012.A00);
                    InterfaceC44543KyP interfaceC44543KyP5 = ((LDQ) c44871L9k.A02(0)).A00;
                    C24750yX.A0C(interfaceC44543KyP5);
                    Account[] accountArrA03 = ((LFt) c44980LFs.A00.A00.get()).A03(false);
                    C24750yX.A0C(accountArrA03);
                    C44984LFy c44984LFy3 = (C44984LFy) c44980LFs.A01.A00.get();
                    C24750yX.A0G(C0RG.A00, 1);
                    ListenableFuture listenableFutureSubmit2 = ((AnonymousClass469) c44984LFy3.A02.A00.get()).submit(new L7R(c44984LFy3, accountArrA03));
                    C24750yX.A0C(listenableFutureSubmit2);
                    C1E6.A0E(new LGU(2, interfaceC44543KyP5, c44980LFs, c36624HaZ), listenableFutureSubmit2, (Executor) c44980LFs.A02.A00.get());
                    return null;
                }
                return line1Number;
            case 17836:
                return A1V(c36624HaZ, c44871L9k);
            case 17841:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                Executor executor = (Executor) C272118f.A01(16421);
                ListenableFuture listenableFutureA00 = ((C44965LEo) C273318u.A05(abstractC36523HXaA013.A00, 66710)).A00("bk.action.caa.FetchSecureFDID");
                InterfaceC44543KyP interfaceC44543KyP6 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP6);
                InterfaceC44543KyP interfaceC44543KyP7 = ((LDQ) c44871L9k.A02(2)).A00;
                C24750yX.A0C(interfaceC44543KyP7);
                C1E6.A0E(new LGU(11, interfaceC44543KyP7, interfaceC44543KyP6, c36624HaZ), listenableFutureA00, executor);
                return null;
            case 17842:
                InterfaceC44543KyP interfaceC44543KyP8 = ((LDQ) c44871L9k.A01()).A00;
                C24750yX.A0C(interfaceC44543KyP8);
                InterfaceC44543KyP interfaceC44543KyP9 = ((LDQ) c44871L9k.A02(2)).A00;
                C24750yX.A0C(interfaceC44543KyP9);
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 != null) {
                    return A14(c118825ig7, c36624HaZ, interfaceC44543KyP9, interfaceC44543KyP8);
                }
                throw AnonymousClass001.A0O();
            case 17846:
                InterfaceC44543KyP interfaceC44543KyP10 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP10);
                Object objA012 = c44871L9k.A01();
                C24750yX.A0K(objA012, "null cannot be cast to non-null type kotlin.String");
                return A1x(c36624HaZ, interfaceC44543KyP10, (String) objA012);
            case 17857:
                return "caa_iteration_v3_perf_msg_6";
            case 17858:
                AbstractC44953LDy.A01(c36624HaZ);
                C271818c c271818c = new C271818c(131160);
                List list5 = c44871L9k.A00;
                Iterable iterable = (Iterable) list5.get(0);
                Object obj9 = list5.get(1);
                C24750yX.A0K(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                ArrayList arrayList = new ArrayList();
                Set setA0x = iterable != null ? AbstractC12100Xa.A0x(iterable) : null;
                for (MJG mjg : MJG.values()) {
                    if (setA0x == null || setA0x.contains(mjg.name)) {
                        if (zBooleanValue) {
                            Date date = new Date(((InterfaceC17960lN) c271818c.get()).now());
                            if (date.after(mjg.startDate) && date.before(mjg.endDate)) {
                                String str8 = mjg.name;
                                C24750yX.A0C(str8);
                                if (!AbstractC18130li.A0V(str8, "fb4a", false) || AbstractC18130li.A0V(str8, "msgr", false) || AbstractC18130li.A0V(str8, MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME, false)) {
                                    arrayList.add(mjg);
                                }
                            }
                        }
                    }
                }
                if (arrayList.size() > 1) {
                    C0VB.A02(arrayList, new C50194OGc(14));
                }
                objBGH = AnonymousClass177.A1R(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MJG mjg2 = (MJG) it.next();
                    C44955LEa c44955LEa = (C44955LEa) AbstractC272018e.A05(131282);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("name", mjg2.name);
                    mapA0w.put("start_date", mjg2.startDate.toString());
                    mapA0w.put("end_date", mjg2.endDate.toString());
                    mapA0w.put(C18M.A00(451), Integer.valueOf((mjg2.groupSize * 100) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS));
                    mapA0w.put("current_group_index", Integer.valueOf(c44955LEa.A03(mjg2, true)));
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    mapA0w2.put(AbstractC22354AkF.A0r(), "not in experiment");
                    int i2 = mjg2.groupCount;
                    for (int i3 = 0; i3 < i2; i3++) {
                        mapA0w2.put(Integer.valueOf(i3), mjg2.A00(i3));
                    }
                    mapA0w.put("groups", mapA0w2);
                    objBGH.add(mapA0w);
                }
                return objBGH;
            case 17859:
                AbstractC36523HXa abstractC36523HXaA014 = AbstractC44953LDy.A01(c36624HaZ);
                C48251My1 c48251My1 = (C48251My1) C272118f.A01(132345);
                List list6 = c44871L9k.A00;
                Object obj10 = list6.get(0);
                C24750yX.A0C(obj10);
                Object obj11 = list6.get(1);
                C24750yX.A0C(obj11);
                C36894Hf4 c36894Hf4 = (C36894Hf4) HYL.A06((HTZ) obj10, (C118825ig) obj11);
                String string = (c36894Hf4 == null || (charSequenceA01 = c36894Hf4.A01()) == null) ? null : charSequenceA01.toString();
                MQZ mqz = c48251My1.A00;
                if (mqz == null) {
                    MQZ mqz2 = new MQZ();
                    mqz2.A01 = null;
                    mqz2.A00 = string;
                    c48251My1.A00 = mqz2;
                } else {
                    mqz.A00 = string;
                }
                ((CredentialManagerSaveHelper) AbstractC93744aC.A0c(abstractC36523HXaA014.A00, 1, 132396)).A01.A00 = string;
                return string;
            case 17860:
                C273418w c273418wA00 = C273518x.A00(16683);
                C273418w c273418wA002 = C273518x.A00(131090);
                C273418w c273418wA003 = C273318u.A00(131826);
                objBGH = false;
                if (!((C4MQ) c273418wA002.A00.get()).Ac4(18305215040077281L)) {
                    String strA2P = A2P(c44871L9k, 0);
                    if (strA2P.length() != 0) {
                        DblLiteCredentials dblLiteCredentialsA01 = ((C37981kX) C273418w.A0D(c273418wA00)).A01(strA2P);
                        boolean z = true;
                        if (dblLiteCredentialsA01 == null) {
                            ((L8B) C273418w.A0D(c273418wA003)).A05();
                        } else {
                            String str9 = dblLiteCredentialsA01.nonce;
                            boolean z2 = str9 == null || str9.length() == 0;
                            z = z2;
                            if (z2) {
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                }
                return objBGH;
            case 17866:
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 != null && c118825ig8.A00 != null) {
                    FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                    C28051Cd c28051Cd = L87.A00;
                    objBGH = fbSharedPreferencesA0W.BGH(c28051Cd);
                    if (objBGH == 0) {
                        String strA0e = C18O.A0e();
                        C48c c48cEdit = fbSharedPreferencesA0W.edit();
                        c48cEdit.CkF(c28051Cd, strA0e);
                        c48cEdit.commit();
                        return strA0e;
                    }
                    return objBGH;
                }
                return line1Number;
            case 17902:
                InterfaceC44543KyP interfaceC44543KyP11 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP11);
                C118825ig c118825ig9 = c36624HaZ.A03;
                if (c118825ig9 != null) {
                    return A13(c118825ig9, c36624HaZ, interfaceC44543KyP11);
                }
                throw AnonymousClass001.A0O();
            case 17986:
                Context context2 = AbstractC44953LDy.A01(c36624HaZ).A00;
                Object systemService = context2.getSystemService("phone");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                TelephonyManager telephonyManager = (TelephonyManager) systemService;
                String str10 = null;
                if (MaV.A00(context2)) {
                    try {
                        line1Number = telephonyManager.getLine1Number();
                        if (line1Number != null && C18O.A1V(line1Number, Patterns.PHONE)) {
                            str10 = line1Number;
                        }
                        line1Number = str10;
                    } catch (SecurityException e) {
                        C18960nH.A0R("MSGBloksCaaLoginGetDevicePhoneNumberImplementation", e, "Security Exception while getting Line 1 Number");
                    }
                    if (line1Number != null) {
                        return "";
                    }
                } else {
                    if (line1Number != null) {
                        str10 = line1Number;
                    }
                    line1Number = str10;
                    if (line1Number != null) {
                    }
                }
                return line1Number;
            case 18014:
                Context context3 = AbstractC44953LDy.A01(c36624HaZ).A00;
                C271918d c271918d = new C271918d(65947);
                C273418w c273418wA004 = C273318u.A00(131826);
                C273418w c273418wA005 = C273318u.A00(115630);
                Object objA022 = c44871L9k.A02(1);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                String str11 = (String) objA022;
                Object objA023 = c44871L9k.A02(2);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.String");
                String str12 = (String) objA023;
                boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(3));
                InterfaceC44543KyP interfaceC44543KyPA01 = LDQ.A01(c44871L9k.A00.get(4));
                CallerContext callerContextA0B = CallerContext.A0B("MSGBloksCaaHandleSaveCredentials");
                FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
                if (zA01) {
                    return A0c(fbUserSessionA00, callerContextA0B, c271918d, c273418wA004, c36624HaZ, interfaceC44543KyPA01, c273418wA005, context3, str12, str11);
                }
                if (interfaceC44543KyPA01 != null) {
                    AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyPA01);
                    return null;
                }
                return line1Number;
            default:
                return A1r(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:355:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x03dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1o(final C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        EnumC44982LFw enumC44982LFwA00;
        Context context;
        Context context2;
        Object objA0p;
        FbFragmentActivity fbFragmentActivity;
        C49956O5t c49956O5t;
        Object objA02;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        C49956O5t c49956O5t2;
        int iA00;
        HashMap mapA02;
        InterfaceC44543KyP interfaceC44543KyPAnO2;
        int iA002;
        C49956O5t c49956O5t3;
        Integer numA00;
        Map mapA022;
        final boolean z;
        int i2;
        boolean z2;
        StringBuilder sbA0k;
        switch (i) {
            case 18031:
                AbstractC44953LDy.A01(c36624HaZ);
                Object objA022 = c44871L9k.A02(0);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                String str = (String) objA022;
                Object objA023 = c44871L9k.A02(1);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) objA023;
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig == null || c118825ig.A00 == null) {
                    return null;
                }
                C48c c48cEdit = C18P.A0W().edit();
                C28051Cd c28051Cd = C1YB.A01;
                C24750yX.A0C(c28051Cd);
                c48cEdit.CkF(c28051Cd, str);
                C28051Cd c28051Cd2 = C1YB.A00;
                C24750yX.A0C(c28051Cd2);
                c48cEdit.CkF(c28051Cd2, str2);
                c48cEdit.commit();
                return null;
            case 18033:
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null || c118825ig2.A00 == null) {
                    return null;
                }
                C48c c48cEdit2 = C18P.A0W().edit();
                C28051Cd c28051Cd3 = C1YB.A01;
                C24750yX.A0C(c28051Cd3);
                c48cEdit2.Co4(c28051Cd3);
                C28051Cd c28051Cd4 = C1YB.A00;
                C24750yX.A0C(c28051Cd4);
                c48cEdit2.Co4(c28051Cd4);
                c48cEdit2.commit();
                return null;
            case 18036:
                String strBGH = ((FbSharedPreferences) C272118f.A01(65663)).BGH(AbstractC47595Mkz.A00);
                return strBGH == null ? "" : strBGH;
            case 18042:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                List list = c44871L9k.A00;
                if (list.size() != 0 && (objA0p = C18N.A0p(list)) != null) {
                    if (abstractC36523HXaA01 instanceof LD7) {
                        FragmentActivity fragmentActivityA05 = A05(abstractC36523HXaA01);
                        C24750yX.A0K(fragmentActivityA05, "null cannot be cast to non-null type com.facebook.bloks.messenger.activity.MSGBloksActivity");
                        fbFragmentActivity = (FbFragmentActivity) fragmentActivityA05;
                    } else {
                        fbFragmentActivity = null;
                    }
                    InterfaceC44543KyP interfaceC44543KyP = ((LDQ) objA0p).A00;
                    C24750yX.A0C(interfaceC44543KyP);
                    if (fbFragmentActivity != null) {
                        fbFragmentActivity.A5G(new LWJ(1, fbFragmentActivity, c36624HaZ, interfaceC44543KyP));
                        return null;
                    }
                }
                return null;
            case 18046:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.Number");
                return Integer.valueOf(A00(((Number) objA024).longValue(), new Date().getTime() / 1000));
            case 18051:
                List list2 = c44871L9k.A00;
                if (list2.size() == 0) {
                    return null;
                }
                return A23(c36624HaZ, list2);
            case 18056:
                C47891Mq1 c47891Mq1 = (C47891Mq1) C272118f.A01(132467);
                AbstractC44953LDy.A00(c36624HaZ);
                return Boolean.valueOf(((FbSharedPreferences) c47891Mq1.A01.A00.get()).Ac7(AbstractC29191Ia.A0h, false));
            case 18059:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 != null) {
                    return A12(c118825ig3, c36624HaZ, c44871L9k, abstractC36523HXaA012);
                }
                return null;
            case 18064:
                return A1X(c36624HaZ, c44871L9k);
            case 18067:
                C47891Mq1 c47891Mq12 = (C47891Mq1) C272118f.A01(132467);
                C0M4 c0m4 = c47891Mq12.A01.A00;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                C28051Cd c28051Cd5 = AbstractC29191Ia.A0V;
                int iAtr = fbSharedPreferences.Atr(c28051Cd5, 0) + 1;
                C48c c48cEdit3 = ((FbSharedPreferences) c0m4.get()).edit();
                c48cEdit3.Ck8(c28051Cd5, iAtr);
                c48cEdit3.commit();
                if (((FbSharedPreferences) c0m4.get()).Atr(c28051Cd5, 0) < 2) {
                    return null;
                }
                long jA00 = C273418w.A00(c47891Mq12.A00);
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.CkB(AbstractC29191Ia.A0W, jA00);
                c48cA0U.commit();
                C1BN.A09();
                C18N.A1I(C18P.A0U(c0m4), AbstractC29191Ia.A0h, true);
                return null;
            case 18069:
                if (c36624HaZ.A03 == null) {
                    return null;
                }
                AbstractC93734aB.A1F(16414).execute(new O8D(C273518x.A00(131552)));
                return null;
            case 18070:
                ((LD1) C272118f.A01(131552)).A02();
                return null;
            case 18077:
                C24750yX.A0K(c44871L9k.A02(0), "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                C273418w c273418wA00 = C273518x.A00(65663);
                User userAwz = ((C4BJ) C272118f.A01(66262)).Awz();
                if (userAwz == null) {
                    return null;
                }
                C28051Cd c28051CdA0S = C18N.A0S(C1YB.A04, userAwz.A17);
                C24750yX.A0C(c28051CdA0S);
                AbstractC22359AkK.A1Q(C273418w.A0A(c273418wA00), c28051CdA0S);
                return null;
            case 18080:
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 == null || c118825ig4.A00 == null) {
                    return null;
                }
                FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) C272118f.A01(65663);
                C28051Cd c28051Cd6 = C1YB.A01;
                C24750yX.A0C(c28051Cd6);
                String strBGH2 = fbSharedPreferences2.BGH(c28051Cd6);
                C28051Cd c28051Cd7 = C1YB.A00;
                C24750yX.A0C(c28051Cd7);
                return C05A.A0D(new C03R("reg_info", strBGH2), new C03R("reg_extra_data", fbSharedPreferences2.BGH(c28051Cd7)));
            case 18083:
                Object objA025 = c44871L9k.A02(0);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.String");
                C48c c48cEdit4 = ((FbSharedPreferences) C272118f.A01(65663)).edit();
                c48cEdit4.CkF(AbstractC47595Mkz.A00, (String) objA025);
                c48cEdit4.commit();
                return null;
            case 18084:
                Object objA026 = c44871L9k.A02(0);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) objA026;
                if (str3.length() == 0) {
                    return null;
                }
                ((C59362mL) C272118f.A01(67732)).A03(str3, "MSGBloksCaaSaveMachineIdImplementation", null, null);
                return null;
            case 18087:
                Object objA027 = c44871L9k.A02(0);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                C118825ig c118825ig5 = (C118825ig) objA027;
                C273418w c273418wA002 = C273518x.A00(65663);
                User userAwz2 = ((C4BJ) C272118f.A01(66262)).Awz();
                if (userAwz2 != null) {
                    C28051Cd c28051CdA0S2 = C18N.A0S(C1YB.A0B, userAwz2.A17);
                    C24750yX.A0C(c28051CdA0S2);
                    C18P.A14(c273418wA002.A00, c28051CdA0S2, false);
                }
                C273418w c273418wA003 = C273518x.A00(131552);
                Executor executorA1F = AbstractC93734aB.A1F(16414);
                FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(c118825ig5.A00);
                if (fbFragmentActivityA0K == null) {
                    return null;
                }
                executorA1F.execute(new OBQ(fbFragmentActivityA0K, c273418wA003));
                return null;
            case 18101:
                List list3 = c44871L9k.A00;
                C36871Heg c36871Heg = (C36871Heg) list3.get(0);
                if (c36871Heg == null) {
                    return null;
                }
                return c36871Heg.A00(c36624HaZ, new C44871L9k(list3.subList(1, list3.size())));
            case 18103:
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                return new C36871Heg(c36624HaZ, interfaceC44543KyP2);
            case 18105:
                InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP3);
                List list4 = c36624HaZ.A0D;
                C24750yX.A0B(list4);
                return new C36871Heg(interfaceC44543KyP3, list4);
            case 18127:
                AbstractC44953LDy.A01(c36624HaZ);
                HTZ htz = (HTZ) c44871L9k.A00.get(0);
                InterfaceC44543KyP interfaceC44543KyPA0B = htz != null ? htz.A0B() : null;
                C118825ig c118825ig6 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig6, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                A2Z(new C48957Ne1((htz == null || interfaceC44543KyPA0B == null) ? null : new OD0(c118825ig6, htz, interfaceC44543KyPA0B), 0), c118825ig6);
                return null;
            case 18128:
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 == null) {
                    throw AnonymousClass001.A0O();
                }
                C48965NeC c48965NeC = C48965NeC.A00;
                C36687Hba c36687Hba = C36687Hba.A03;
                Context context3 = c118825ig7.A00;
                C24750yX.A0C(context3);
                c36687Hba.A04(context3, new C41737Jmi(false, true), c48965NeC, c118825ig7);
                return null;
            case 18129:
                return HY6.A00.BIl();
            case 18132:
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 != null) {
                    return A10(c118825ig8, c36624HaZ, c44871L9k);
                }
                throw AnonymousClass001.A0O();
            case 18134:
                AbstractC44953LDy.A01(c36624HaZ);
                final InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                Object objA01 = c44871L9k.A01();
                C24750yX.A0C(objA01);
                HTZ htz2 = (HTZ) objA01;
                Object objA028 = c44871L9k.A02(2);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                final C118825ig c118825ig9 = (C118825ig) objA028;
                List list5 = c44871L9k.A00;
                Number number = (Number) list5.get(3);
                String str4 = (String) list5.get(4);
                Number number2 = (Number) list5.get(5);
                Number number3 = (Number) list5.get(6);
                Object obj = list5.get(7);
                InterfaceC44543KyP interfaceC44543KyP5 = obj != null ? ((LDQ) obj).A00 : null;
                final N4G n4g = new N4G();
                Long lA0Y = number != null ? AbstractC93744aC.A0Y(number) : null;
                Long lA0Y2 = number2 != null ? AbstractC93744aC.A0Y(number2) : null;
                Long lA0Y3 = number3 != null ? AbstractC93744aC.A0Y(number3) : null;
                final Context context4 = c118825ig9.A00;
                String strA2M = A2M(htz2, "date");
                String strA11 = AbstractC22357AkI.A11(htz2, "calendar", 35);
                Calendar calendar = str4 != null ? Calendar.getInstance(TimeZone.getTimeZone(str4)) : Calendar.getInstance();
                if (lA0Y != null) {
                    calendar.setTimeInMillis(lA0Y.longValue() * 1000);
                }
                switch (strA2M.hashCode()) {
                    case -1160567386:
                        if (strA2M.equals("date_and_time")) {
                            z = true;
                            final boolean z3 = c118825ig9.A05;
                            if (!strA11.equals("wheels")) {
                                i2 = C01942._name_removed__res_0x7f1f00f0;
                                if (z3) {
                                    i2 = C01942._name_removed__res_0x7f1f00ef;
                                }
                                z2 = true;
                            } else {
                                if (!strA11.equals("calendar")) {
                                    sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Unexpected date picker style: ");
                                    sbA0k.append(strA11);
                                    AbstractC36971HgL.A02("CDSDateTimePickerUtils", sbA0k.toString());
                                    return null;
                                }
                                i2 = C01942._name_removed__res_0x7f1f00ec;
                                z2 = false;
                            }
                            if (str4 != null) {
                                TimeZone.getTimeZone(str4).getDisplayName(Locale.US);
                            }
                            final InterfaceC44543KyP interfaceC44543KyP6 = interfaceC44543KyP5;
                            final Calendar calendar2 = calendar;
                            DatePickerDialog datePickerDialog = new DatePickerDialog(context4, i2, new DatePickerDialog.OnDateSetListener() { // from class: X.NQR
                                @Override // android.app.DatePickerDialog.OnDateSetListener
                                public final void onDateSet(DatePicker datePicker, int i3, int i4, int i5) {
                                    Calendar calendar3 = calendar2;
                                    boolean z4 = z;
                                    Context context5 = context4;
                                    C118825ig c118825ig10 = c118825ig9;
                                    InterfaceC44543KyP interfaceC44543KyP7 = interfaceC44543KyP4;
                                    InterfaceC44543KyP interfaceC44543KyP8 = interfaceC44543KyP6;
                                    C36624HaZ c36624HaZ2 = c36624HaZ;
                                    boolean z5 = z3;
                                    calendar3.set(i3, i4, i5);
                                    if (z4) {
                                        JBO.A00(context5, c118825ig10, c36624HaZ2, interfaceC44543KyP7, interfaceC44543KyP8, calendar3, z5);
                                    } else {
                                        AbstractC44813L6s.A17(c36624HaZ2, interfaceC44543KyP7, String.valueOf(AbstractC93734aB.A07(calendar3.getTimeInMillis())));
                                    }
                                }
                            }, calendar.get(1), calendar.get(2), calendar.get(5));
                            if (lA0Y2 != null) {
                                datePickerDialog.getDatePicker().setMinDate(A01(lA0Y2, str4));
                            }
                            if (lA0Y3 != null) {
                                datePickerDialog.getDatePicker().setMaxDate(A01(lA0Y3, str4));
                            }
                            if (z2) {
                                C24750yX.A0G(context4, 0);
                                datePickerDialog.setTitle(C18N.A0t(context4, 2132021332));
                            }
                            C24750yX.A0G(context4, 0);
                            datePickerDialog.setButton(-1, C18N.A0t(context4, 2132021337), datePickerDialog);
                            if (interfaceC44543KyP5 != null) {
                                datePickerDialog.setOnCancelListener(new NQU(1, c118825ig9, c36624HaZ, interfaceC44543KyP5));
                            }
                            datePickerDialog.show();
                            return null;
                        }
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unexpected picker mode: ");
                        sbA0k.append(strA2M);
                        AbstractC36971HgL.A02("CDSDateTimePickerUtils", sbA0k.toString());
                        return null;
                    case 3076014:
                        if (strA2M.equals("date")) {
                            z = false;
                            final boolean z32 = c118825ig9.A05;
                            if (!strA11.equals("wheels")) {
                            }
                            if (str4 != null) {
                            }
                            final InterfaceC44543KyP interfaceC44543KyP62 = interfaceC44543KyP5;
                            final Calendar calendar22 = calendar;
                            DatePickerDialog datePickerDialog2 = new DatePickerDialog(context4, i2, new DatePickerDialog.OnDateSetListener() { // from class: X.NQR
                                @Override // android.app.DatePickerDialog.OnDateSetListener
                                public final void onDateSet(DatePicker datePicker, int i3, int i4, int i5) {
                                    Calendar calendar3 = calendar22;
                                    boolean z4 = z;
                                    Context context5 = context4;
                                    C118825ig c118825ig10 = c118825ig9;
                                    InterfaceC44543KyP interfaceC44543KyP7 = interfaceC44543KyP4;
                                    InterfaceC44543KyP interfaceC44543KyP8 = interfaceC44543KyP62;
                                    C36624HaZ c36624HaZ2 = c36624HaZ;
                                    boolean z5 = z32;
                                    calendar3.set(i3, i4, i5);
                                    if (z4) {
                                        JBO.A00(context5, c118825ig10, c36624HaZ2, interfaceC44543KyP7, interfaceC44543KyP8, calendar3, z5);
                                    } else {
                                        AbstractC44813L6s.A17(c36624HaZ2, interfaceC44543KyP7, String.valueOf(AbstractC93734aB.A07(calendar3.getTimeInMillis())));
                                    }
                                }
                            }, calendar.get(1), calendar.get(2), calendar.get(5));
                            if (lA0Y2 != null) {
                            }
                            if (lA0Y3 != null) {
                            }
                            if (z2) {
                            }
                            C24750yX.A0G(context4, 0);
                            datePickerDialog2.setButton(-1, C18N.A0t(context4, 2132021337), datePickerDialog2);
                            if (interfaceC44543KyP5 != null) {
                            }
                            datePickerDialog2.show();
                            return null;
                        }
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unexpected picker mode: ");
                        sbA0k.append(strA2M);
                        AbstractC36971HgL.A02("CDSDateTimePickerUtils", sbA0k.toString());
                        return null;
                    case 3560141:
                        if (strA2M.equals("time")) {
                            JBO.A00(context4, c118825ig9, c36624HaZ, interfaceC44543KyP4, interfaceC44543KyP5, calendar, c118825ig9.A05);
                            return null;
                        }
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unexpected picker mode: ");
                        sbA0k.append(strA2M);
                        AbstractC36971HgL.A02("CDSDateTimePickerUtils", sbA0k.toString());
                        return null;
                    default:
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unexpected picker mode: ");
                        sbA0k.append(strA2M);
                        AbstractC36971HgL.A02("CDSDateTimePickerUtils", sbA0k.toString());
                        return null;
                }
            case 18135:
                AbstractC44953LDy.A01(c36624HaZ);
                List list6 = c44871L9k.A00;
                Object obj2 = list6.get(0);
                C24750yX.A0C(obj2);
                HTZ htz3 = (HTZ) obj2;
                Object obj3 = list6.get(1);
                C24750yX.A0C(obj3);
                HTZ htz4 = (HTZ) obj3;
                Object obj4 = list6.get(2);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
                Map map = (Map) obj4;
                C118825ig c118825igA0A = A0A(c36624HaZ, c44871L9k, 3);
                Map mapA2U = A2U(c36624HaZ, htz4, 44);
                HTZ htzA0F = A0F(htz3);
                if (htzA0F != null) {
                    iA002 = MaD.A00(AbstractC22357AkI.A11(htzA0F, "adjust_pan", 38));
                    InterfaceC44543KyP interfaceC44543KyPAnO3 = htzA0F.AnO(40);
                    if (interfaceC44543KyPAnO3 != null) {
                        c49956O5t3 = new C49956O5t(c118825igA0A, c36624HaZ, interfaceC44543KyPAnO3, 1);
                    }
                    numA00 = MaC.A00(A2M(htzA0F, "none"));
                    boolean z4 = htzA0F.getBoolean(48, false);
                    C48198Mvn c48198MvnA00 = AbstractC47011Mae.A00(c36624HaZ, htz3);
                    c48198MvnA00.A07 = AbstractC44978LFp.A04(c36624HaZ, htz4);
                    String strA04 = LFN.A04(htz3);
                    mapA022 = LDT.A02(map);
                    if (mapA022 == null) {
                        mapA022 = C05A.A0E();
                    }
                    A2Z(new C48964NeB(c48198MvnA00, c36624HaZ, htz3, c49956O5t3, numA00, strA04, mapA022, mapA2U, iA002, z4), c118825igA0A);
                    return null;
                }
                iA002 = 32;
                c49956O5t3 = null;
                if (htzA0F != null) {
                    numA00 = MaC.A00(A2M(htzA0F, "none"));
                    if (htzA0F.getBoolean(48, false)) {
                    }
                    C48198Mvn c48198MvnA002 = AbstractC47011Mae.A00(c36624HaZ, htz3);
                    c48198MvnA002.A07 = AbstractC44978LFp.A04(c36624HaZ, htz4);
                    String strA042 = LFN.A04(htz3);
                    mapA022 = LDT.A02(map);
                    if (mapA022 == null) {
                    }
                    A2Z(new C48964NeB(c48198MvnA002, c36624HaZ, htz3, c49956O5t3, numA00, strA042, mapA022, mapA2U, iA002, z4), c118825igA0A);
                    return null;
                }
                numA00 = C0RG.A0N;
                C48198Mvn c48198MvnA0022 = AbstractC47011Mae.A00(c36624HaZ, htz3);
                c48198MvnA0022.A07 = AbstractC44978LFp.A04(c36624HaZ, htz4);
                String strA0422 = LFN.A04(htz3);
                mapA022 = LDT.A02(map);
                if (mapA022 == null) {
                }
                A2Z(new C48964NeB(c48198MvnA0022, c36624HaZ, htz3, c49956O5t3, numA00, strA0422, mapA022, mapA2U, iA002, z4), c118825igA0A);
                return null;
            case 18136:
                C118825ig c118825ig10 = c36624HaZ.A03;
                if (c118825ig10 == null) {
                    throw AnonymousClass001.A0O();
                }
                A2Y(new C48957Ne1(AbstractC44810L6p.A0e(c44871L9k, 0), 1), c118825ig10);
                return null;
            case 18137:
                C118825ig c118825ig11 = c36624HaZ.A03;
                if (c118825ig11 == null) {
                    throw AnonymousClass001.A0O();
                }
                A2Z(new C48957Ne1(AbstractC36981HgV.A00(AbstractC22357AkI.A11((HTZ) AbstractC44810L6p.A0e(c44871L9k, 0), "default", 35)), 2), c118825ig11);
                return null;
            case 18139:
                C118825ig c118825ig12 = c36624HaZ.A03;
                if (c118825ig12 == null) {
                    throw AnonymousClass001.A0O();
                }
                List list7 = c44871L9k.A00;
                HTZ htz5 = (HTZ) list7.get(0);
                Object obj5 = list7.get(2);
                if (obj5 == null) {
                    C24750yX.A0K(obj5, "null cannot be cast to non-null type java.util.HashMap<kotlin.Any, kotlin.Any>");
                    throw C0RU.createAndThrow();
                }
                HashMap map2 = (HashMap) obj5;
                if (htz5 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C49946O5f c49946O5f = new C49946O5f(AbstractC47011Mae.A00(c36624HaZ, htz5));
                String strA043 = LFN.A04(htz5);
                HashMap mapA023 = LDT.A02(map2);
                ArrayList arrayList = new ArrayList();
                if (mapA023 == null) {
                    mapA023 = AnonymousClass001.A0w();
                }
                Ne3 ne3 = new Ne3(new LGO(null, null, null, null, null, strA043, null, null, mapA023, arrayList, null, null, null, -1, LFN.A00(htz5), -1L, -1L, false, false), c49946O5f, htz5);
                C36687Hba c36687Hba2 = C36687Hba.A03;
                Context context5 = c118825ig12.A00;
                C24750yX.A0C(context5);
                c36687Hba2.A05(context5, new C41737Jmi(false, true), ne3, c118825ig12, null);
                return null;
            case 18140:
                List list8 = c44871L9k.A00;
                Object obj6 = list8.get(0);
                C24750yX.A0C(obj6);
                HTZ htz6 = (HTZ) obj6;
                HTZ htz7 = (HTZ) list8.get(1);
                Object obj7 = list8.get(2);
                C24750yX.A0K(obj7, "null cannot be cast to non-null type java.util.HashMap<kotlin.Any, kotlin.Any>");
                HashMap map3 = (HashMap) obj7;
                C118825ig c118825igA0A2 = A0A(c36624HaZ, c44871L9k, 3);
                Map mapA2U2 = A2U(c36624HaZ, htz7, 38);
                HTZ htzA0F2 = A0F(htz6);
                if (htzA0F2 == null || (interfaceC44543KyPAnO2 = htzA0F2.AnO(40)) == null) {
                    c49956O5t2 = null;
                    if (htzA0F2 == null) {
                        iA00 = 32;
                    }
                    C49946O5f c49946O5f2 = new C49946O5f(AbstractC47011Mae.A00(c36624HaZ, htz6));
                    String strA044 = LFN.A04(htz6);
                    mapA02 = LDT.A02(map3);
                    ArrayList arrayList2 = new ArrayList();
                    String strA03 = LFN.A03(htz6);
                    if (mapA02 == null) {
                        mapA02 = AnonymousClass001.A0w();
                    }
                    LGO lgo = new LGO(null, null, null, null, strA03, strA044, null, null, mapA02, arrayList2, null, mapA2U2, mapA2U2, -1, LFN.A00(htz6), -1L, -1L, false, false);
                    String string = htz7.getString(36);
                    EnumC36980HgU enumC36980HgUA00 = AbstractC36981HgV.A00(string != null ? string : "default");
                    if (htzA0F2 != null) {
                        htzA0F2.getBoolean(48, false);
                    }
                    C48962Ne8 c48962Ne8 = new C48962Ne8(enumC36980HgUA00, lgo, c49946O5f2, htz6, c49956O5t2, iA00);
                    C36687Hba c36687Hba3 = C36687Hba.A03;
                    Context context6 = c118825igA0A2.A00;
                    C24750yX.A0C(context6);
                    c36687Hba3.A04(context6, new C41737Jmi(false, true), c48962Ne8, c118825igA0A2);
                    return null;
                }
                c49956O5t2 = new C49956O5t(c118825igA0A2, c36624HaZ, interfaceC44543KyPAnO2, 2);
                String string2 = htzA0F2.getString(38);
                iA00 = MaD.A00(string2 != null ? string2 : "adjust_pan");
                C49946O5f c49946O5f22 = new C49946O5f(AbstractC47011Mae.A00(c36624HaZ, htz6));
                String strA0442 = LFN.A04(htz6);
                mapA02 = LDT.A02(map3);
                ArrayList arrayList22 = new ArrayList();
                String strA032 = LFN.A03(htz6);
                if (mapA02 == null) {
                }
                LGO lgo2 = new LGO(null, null, null, null, strA032, strA0442, null, null, mapA02, arrayList22, null, mapA2U2, mapA2U2, -1, LFN.A00(htz6), -1L, -1L, false, false);
                String string3 = htz7.getString(36);
                EnumC36980HgU enumC36980HgUA002 = AbstractC36981HgV.A00(string3 != null ? string3 : "default");
                if (htzA0F2 != null) {
                }
                C48962Ne8 c48962Ne82 = new C48962Ne8(enumC36980HgUA002, lgo2, c49946O5f22, htz6, c49956O5t2, iA00);
                C36687Hba c36687Hba32 = C36687Hba.A03;
                Context context62 = c118825igA0A2.A00;
                C24750yX.A0C(context62);
                c36687Hba32.A04(context62, new C41737Jmi(false, true), c48962Ne82, c118825igA0A2);
                return null;
            case 18143:
                C118825ig c118825ig13 = c36624HaZ.A03;
                if (c118825ig13 == null) {
                    throw AnonymousClass001.A0O();
                }
                List list9 = c44871L9k.A00;
                A2Y(new C48956Ne0(AbstractC36981HgV.A00(AbstractC22357AkI.A11((HTZ) list9.get(1), "default", 35)), AbstractC44811L6q.A0i(list9, 0)), c118825ig13);
                return null;
            case 18144:
                InterfaceC44543KyP interfaceC44543KyPA01 = LDQ.A01(c44871L9k.A00.get(0));
                C118825ig c118825ig14 = c36624HaZ.A03;
                if (c118825ig14 == null || (context2 = c118825ig14.A00) == null) {
                    return null;
                }
                if (interfaceC44543KyPA01 == null) {
                    NP3.A05(context2, null);
                    return null;
                }
                NP3.A05(context2, new C49955O5s(c36624HaZ, interfaceC44543KyPA01, 0));
                return null;
            case 18145:
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz8 = (HTZ) objA029;
                String string4 = htz8.getString(38);
                if (string4 != null) {
                    EnumEntries enumEntries = EnumC44982LFw.A01;
                    enumC44982LFwA00 = AbstractC44983LFx.A00(string4);
                } else {
                    enumC44982LFwA00 = null;
                }
                ColorData colorDataA02 = AbstractC44978LFp.A02(htz8.A08());
                C118825ig c118825ig15 = c36624HaZ.A03;
                if (c118825ig15 == null || (context = c118825ig15.A00) == null) {
                    return null;
                }
                NP3.A02(context, null, colorDataA02, enumC44982LFwA00, null);
                return null;
            case 18148:
                List list10 = c44871L9k.A00;
                Object obj8 = list10.get(0);
                C24750yX.A0C(obj8);
                HTZ htz9 = (HTZ) obj8;
                Object obj9 = list10.get(1);
                C24750yX.A0C(obj9);
                String str5 = (String) obj9;
                Object obj10 = list10.get(2);
                C24750yX.A0K(obj10, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Object obj11 = list10.get(3);
                C24750yX.A0K(obj11, "null cannot be cast to non-null type java.util.HashMap<kotlin.Any, kotlin.Any>");
                HashMap map4 = (HashMap) obj11;
                C118825ig c118825igA0A3 = A0A(c36624HaZ, c44871L9k, 4);
                Map mapA2U3 = A2U(c36624HaZ, (HTZ) obj10, 36);
                HTZ htzA0F3 = A0F(htz9);
                if (htzA0F3 == null || (interfaceC44543KyPAnO = htzA0F3.AnO(40)) == null) {
                    c49956O5t = null;
                    if (htzA0F3 != null) {
                    }
                    C49946O5f c49946O5f3 = new C49946O5f(AbstractC47011Mae.A00(c36624HaZ, htz9));
                    String strA045 = LFN.A04(htz9);
                    objA02 = LDT.A02(map4);
                    if (objA02 == null) {
                        objA02 = C05A.A0E();
                    }
                    C24750yX.A0K(objA02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                    LGO lgo3 = new LGO(null, null, null, null, null, strA045, null, null, (HashMap) objA02, AnonymousClass001.A0t(), null, mapA2U3, mapA2U3, -1, LFN.A00(htz9), -1L, -1L, false, false);
                    String strA05 = LFN.A05(htz9);
                    A2Z(new C48958Ne4(lgo3, c49946O5f3, htz9, c49956O5t, str5), c118825igA0A3);
                    return strA05;
                }
                c49956O5t = new C49956O5t(c118825igA0A3, c36624HaZ, interfaceC44543KyPAnO, 0);
                MaD.A00(AbstractC22357AkI.A11(htzA0F3, "adjust_pan", 38));
                htzA0F3.getBoolean(48, false);
                C49946O5f c49946O5f32 = new C49946O5f(AbstractC47011Mae.A00(c36624HaZ, htz9));
                String strA0452 = LFN.A04(htz9);
                objA02 = LDT.A02(map4);
                if (objA02 == null) {
                }
                C24750yX.A0K(objA02, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                LGO lgo32 = new LGO(null, null, null, null, null, strA0452, null, null, (HashMap) objA02, AnonymousClass001.A0t(), null, mapA2U3, mapA2U3, -1, LFN.A00(htz9), -1L, -1L, false, false);
                String strA052 = LFN.A05(htz9);
                A2Z(new C48958Ne4(lgo32, c49946O5f32, htz9, c49956O5t, str5), c118825igA0A3);
                return strA052;
            case 18151:
                C118825ig c118825ig16 = c36624HaZ.A03;
                if (c118825ig16 == null) {
                    throw AnonymousClass001.A0O();
                }
                Object objA0e = AbstractC44810L6p.A0e(c44871L9k, 0);
                if (objA0e == null) {
                    throw AnonymousClass001.A0P("screen id is missing");
                }
                A2Y(new Ne2((String) objA0e, 1), c118825ig16);
                return null;
            default:
                return A1p(c36624HaZ, c44871L9k, i);
        }
    }

    public static Object A1p(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        int iIntValue;
        float width;
        String strA0Z;
        int i2;
        String str = null;
        switch (i) {
            case 18170:
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.Number");
                String string = objA01.toString();
                C24750yX.A0C(string);
                Object objA02 = c44871L9k.A02(2);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Number) objA02).longValue();
                Object objA022 = c44871L9k.A02(3);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue2 = ((Number) objA022).intValue();
                Object objA023 = c44871L9k.A02(4);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue2 = ((Number) objA023).longValue();
                C118825ig c118825ig = c36624HaZ.A03;
                C24750yX.A0K(c118825ig, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                Context context = c118825ig.A00;
                C24750yX.A0C(context);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
                if (fragmentActivity != null) {
                    return A0V(jLongValue2, iIntValue2, jLongValue, fbUserSessionA06, context, string, fragmentActivity);
                }
                return str;
            case 18181:
                Object objA00 = c44871L9k.A00();
                C24750yX.A0C(objA00);
                HTZ htz = (HTZ) objA00;
                List list = c44871L9k.A00;
                String str2 = (String) list.get(1);
                String str3 = (String) list.get(2);
                if (str3 == null) {
                    str3 = "start";
                }
                return A1H(c36624HaZ, htz, str3, str2);
            case 18183:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Object objA025 = c44871L9k.A02(1);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue3 = ((Number) objA025).intValue();
                boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(2));
                C22873At5 c22873At5 = (C22873At5) HYL.A06((HTZ) objA024, A0A(c36624HaZ, c44871L9k, 3));
                if (c22873At5 != null) {
                    c22873At5.A01(iIntValue3, zA01);
                    return null;
                }
                return str;
            case 18184:
                Object objA026 = c44871L9k.A02(0);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                String strA00 = AbstractC36964HgE.A00(c44871L9k.A02(1));
                boolean zA012 = AbstractC36841HeB.A01(c44871L9k.A02(2));
                C22873At5 c22873At52 = (C22873At5) HYL.A06((HTZ) objA026, A0A(c36624HaZ, c44871L9k, 3));
                if (c22873At52 != null) {
                    if (!C2IO.A03()) {
                        throw AnonymousClass001.A0T("setIndexById cannot be called from a background thread.");
                    }
                    List list2 = ((AbstractC36820Hdo) c22873At52.A01).A03;
                    int size = list2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            String id = ((C36825Hdu) list2.get(i3)).A01.getId();
                            if (id == null || !id.equals(strA00)) {
                                i3++;
                            } else if (i3 >= 0) {
                                c22873At52.A01(i3, zA012);
                                return null;
                            }
                        }
                    }
                }
                return str;
            case 18197:
                Object obj = c44871L9k.A00.get(0);
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                View viewA05 = ((HTZ) obj).A05(c36624HaZ.A03);
                if (viewA05 != null) {
                    return Integer.valueOf(viewA05.getHeight());
                }
                return str;
            case 18198:
                Object objA027 = c44871L9k.A02(0);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Object objA028 = c44871L9k.A02(1);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) objA028;
                View viewA052 = ((HTZ) objA027).A05(c36624HaZ.A03);
                width = viewA052 != null ? viewA052.getHeight() : 0;
                if (str4 == null || !str4.equalsIgnoreCase("px")) {
                    if (str4 == null || !str4.equalsIgnoreCase("dp")) {
                        strA0Z = AbstractC10760Rg.A0Z("Unrecognised unit string ", str4);
                        i2 = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
                        AbstractC36971HgL.A02(AbstractC56223RyW.A00(i2), strA0Z);
                        return null;
                    }
                    Context context2 = HY0.A00().A00;
                    C24750yX.A0C(context2);
                    width = AbstractC41124JcZ.A01(context2, width);
                }
                return AbstractC36841HeB.A00(width);
            case 18200:
                Object obj2 = c44871L9k.A00.get(0);
                C24750yX.A0K(obj2, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                View viewA053 = ((HTZ) obj2).A05(c36624HaZ.A03);
                if (viewA053 != null) {
                    return Integer.valueOf(viewA053.getWidth());
                }
                return str;
            case 18201:
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Object objA0210 = c44871L9k.A02(1);
                C24750yX.A0K(objA0210, "null cannot be cast to non-null type kotlin.String");
                String str5 = (String) objA0210;
                View viewA054 = ((HTZ) objA029).A05(c36624HaZ.A03);
                width = viewA054 != null ? viewA054.getWidth() : 0;
                if (str5 == null || !str5.equalsIgnoreCase("px")) {
                    if (str5 == null || !str5.equalsIgnoreCase("dp")) {
                        strA0Z = AbstractC10760Rg.A0Z("Unrecognised unit string ", str5);
                        i2 = 105;
                        AbstractC36971HgL.A02(AbstractC56223RyW.A00(i2), strA0Z);
                        return null;
                    }
                    Context context22 = HY0.A00().A00;
                    C24750yX.A0C(context22);
                    width = AbstractC41124JcZ.A01(context22, width);
                }
                return AbstractC36841HeB.A00(width);
            case 18202:
                return A2V(c36624HaZ, c44871L9k);
            case 18211:
                return c36624HaZ.A03;
            case 18219:
                Object objA0211 = c44871L9k.A02(0);
                C24750yX.A0K(objA0211, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue3 = ((Number) objA0211).longValue();
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC50107OCt(A0A(c36624HaZ, c44871L9k, 2), c36624HaZ, interfaceC44543KyP), jLongValue3);
                return null;
            case 18225:
                String str6 = (String) c44871L9k.A02(0);
                List list3 = c44871L9k.A00;
                if (list3.size() >= 2) {
                    Object obj3 = list3.get(1);
                    if (obj3 == null) {
                        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Number");
                        throw C0RU.createAndThrow();
                    }
                    iIntValue = ((Number) obj3).intValue();
                } else {
                    iIntValue = 0;
                }
                List list4 = c36624HaZ.A0D;
                if (iIntValue <= (list4 != null ? list4.size() : 0)) {
                    return LDS.A00(c36624HaZ, LDS.A01(C0RG.A01, str6, list4, iIntValue));
                }
                throw AnonymousClass001.A0L("Depth supplied should never exceed the size of the key path.");
            case 18248:
                Object objA0212 = c44871L9k.A02(0);
                C24750yX.A0K(objA0212, "null cannot be cast to non-null type kotlin.String");
                Object objA0213 = c44871L9k.A02(1);
                C24750yX.A0K(objA0213, "null cannot be cast to non-null type kotlin.String");
                NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.getDefault());
                currencyInstance.setCurrency(Currency.getInstance((String) objA0212));
                String strA01 = new C03L("\\D").A01((String) objA0213, "");
                if (strA01.length() <= 0) {
                    strA01 = ConstantsKt.CAMERA_ID_FRONT;
                }
                double d = Double.parseDouble(strA01) / Math.pow(10.0d, currencyInstance.getCurrency().getDefaultFractionDigits());
                str = d > 0.0d ? currencyInstance.format(d) : currencyInstance.format(0.0d);
                if (d > 2.147483646E9d) {
                    return C24750yX.A05(str, 0, AbstractC44810L6p.A03(str, 1));
                }
                return str;
            case 18282:
                Object obj4 = c44871L9k.A00.get(0);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list5 = (List) obj4;
                if (C18960nH.A01.BYv(5)) {
                    try {
                        ArrayList arrayListA1R = AnonymousClass177.A1R(list5);
                        Iterator it = list5.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(A2R(it.next()));
                        }
                        C18960nH.A01(5, "BKS::debugLog", C18O.A0j(", ", arrayListA1R, null));
                    } catch (Exception e) {
                        C18960nH.A0H("BKS::debugLog", "Failed to log", e);
                    }
                }
                C24750yX.A0G(list5, 0);
                return null;
            case 18284:
                str = c36624HaZ.A01;
                if (str == null) {
                    throw C18N.A0j();
                }
                return str;
            case 18285:
                return Integer.valueOf(Build.VERSION.SDK_INT);
            case 18287:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 != null) {
                    return A1v(c36624HaZ, c44871L9k, c118825ig2, abstractC36523HXaA01);
                }
                return str;
            case 18290:
                return AbstractC47472Mih.A00.getValue();
            default:
                return A1q(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:326:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1q(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        Object objA00;
        C118825ig c118825ig;
        Context context;
        Integer num;
        Context context2;
        Context context3;
        C36443HSz c36443HSzA0Y;
        Cursor cursorA01;
        String string;
        String string2;
        switch (i) {
            case 17789:
                Object obj = c44871L9k.A00.get(0);
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0K(interfaceC44543KyP, "null cannot be cast to non-null type com.instagram.common.lispy.lang.Expression");
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC44485KxR interfaceC44485KxRA05 = HYL.A05(c118825ig2, "gs");
                if (interfaceC44485KxRA05 == null || !(interfaceC44485KxRA05 instanceof C36620HaV)) {
                    AbstractC36971HgL.A02("BloksLegacyDataModule", "Global State Module not found");
                    return null;
                }
                C36621HaW c36621HaW = ((C36620HaV) interfaceC44485KxRA05).A00;
                synchronized (c36621HaW) {
                    Object obj2 = c36621HaW.A00.get(str);
                    try {
                        objA00 = AbstractC36681HbU.A00(c36624HaZ, AbstractC44812L6r.A0w(obj2), interfaceC44543KyP);
                    } catch (Exception unused) {
                        objA00 = obj2;
                    }
                    if (c36624HaZ.A01 == null) {
                        throw C18N.A0j();
                    }
                    A2c(C0RG.A01, str);
                    c36621HaW.A01(str, objA00);
                }
                return null;
            case 18037:
                Object obj3 = c44871L9k.A00.get(0);
                if (obj3 == null) {
                    throw AnonymousClass001.A0P("bk.action.caa.reg.FetchDeviceOwnerNamePrefills requires arguments");
                }
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) obj3).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 != null && (context3 = c118825ig3.A00) != null) {
                    AbstractC272018e.A05(147608);
                    ContentResolver contentResolver = context3.getContentResolver();
                    int iCheckCallingOrSelfPermission = context3.checkCallingOrSelfPermission("android.permission.READ_CONTACTS");
                    int iCheckCallingOrSelfPermission2 = context3.checkCallingOrSelfPermission("android.permission.READ_PROFILE");
                    if (iCheckCallingOrSelfPermission == 0 && iCheckCallingOrSelfPermission2 == 0) {
                        try {
                            cursorA01 = C09J.A01(contentResolver, ContactsContract.Profile.CONTENT_URI, null, null, null, null, -2115510742);
                        } catch (Exception unused2) {
                        }
                        if (cursorA01 != null) {
                            try {
                                if (cursorA01.moveToFirst()) {
                                    int columnIndex = cursorA01.getColumnIndex("display_name");
                                    string = columnIndex >= 0 ? cursorA01.getString(columnIndex) : null;
                                    int columnIndex2 = cursorA01.getColumnIndex("display_name_alt");
                                    string2 = columnIndex2 >= 0 ? cursorA01.getString(columnIndex2) : null;
                                } else {
                                    string = null;
                                    string2 = null;
                                }
                            } catch (Exception unused3) {
                            } finally {
                                cursorA01.close();
                            }
                            if (string == null && string2 == null) {
                                c36443HSzA0Y = AbstractC44810L6p.A0Y();
                                c36443HSzA0Y.A04(LigerHttpResponseHandler.DEFAULT_REASON, 0);
                                c36443HSzA0Y.A04(null, 1);
                                c36443HSzA0Y.A04(null, 2);
                                c36443HSzA0Y.A04(null, 3);
                            } else {
                                List listA0w = C17700kr.A00;
                                List listA0w2 = listA0w;
                                if (string != null) {
                                    listA0w = C18O.A0w(string, " ", 0);
                                }
                                if (string2 != null) {
                                    listA0w2 = C18O.A0w(string2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                }
                                if (listA0w2.size() > 1) {
                                    Object objA0j = listA0w2.get(0);
                                    Object objA0j2 = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, listA0w2.subList(1, listA0w2.size()), null);
                                    if (objA0j2 == null || objA0j == null) {
                                        objA0j2 = listA0w.get(0);
                                        objA0j = C18O.A0j(" ", listA0w.subList(1, listA0w.size()), null);
                                    }
                                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                                    c36443HSzA0Y.A04("success", 0);
                                    c36443HSzA0Y.A04(objA0j2, 1);
                                    c36443HSzA0Y.A04(objA0j, 2);
                                    c36443HSzA0Y.A04(string, 3);
                                }
                            }
                        }
                        return C0Es.A00;
                    }
                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    c36443HSzA0Y.A04("failure", 0);
                    c36443HSzA0Y.A04(null, 1);
                    c36443HSzA0Y.A04(null, 2);
                    c36443HSzA0Y.A04(null, 3);
                    AbstractC36680HbT.A00(c36624HaZ, c36443HSzA0Y.A01(), interfaceC44543KyP2);
                    return C0Es.A00;
                }
                return null;
            case 18146:
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz = (HTZ) objA02;
                ColorData colorDataA01 = AbstractC44978LFp.A01(htz.B0l(36));
                float fAp7 = htz.Ap7(35, 0.0f);
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 == null || (context2 = c118825ig4.A00) == null) {
                    throw AnonymousClass001.A0O();
                }
                C44944LDo c44944LDoA00 = NO5.A00(context2);
                if (c44944LDoA00 == null) {
                    throw AnonymousClass001.A0P("Cannot update modal container without an existing bottom sheet.");
                }
                LDX ldx = c44944LDoA00.A01;
                c44944LDoA00.A00.requireContext();
                LDY ldy = ldx.A03;
                if (ldy != null) {
                    InterfaceC44388Kvr interfaceC44388Kvr = ldx.A0B;
                    if (interfaceC44388Kvr == null) {
                        C24750yX.A0O("isDarkModeProvider");
                        throw C0RU.createAndThrow();
                    }
                    int i2 = ldy.A00;
                    int iA00 = colorDataA01 != null ? AbstractC44812L6r.A00(colorDataA01, interfaceC44388Kvr) : 16777215;
                    if (i2 != iA00) {
                        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), AnonymousClass001.A1a(Integer.valueOf(i2), iA00));
                        valueAnimatorOfObject.setDuration(((long) fAp7) * 1000);
                        valueAnimatorOfObject.addUpdateListener(new C36856HeR(iA00, 1, ldy));
                        C0ID.A00(valueAnimatorOfObject);
                        return null;
                    }
                }
                return null;
            case 18182:
                HTZ htz2 = (HTZ) c44871L9k.A02(0);
                HTZ htz3 = (HTZ) c44871L9k.A02(1);
                C22873At5 c22873At5 = (C22873At5) HYL.A06(htz2, A0A(c36624HaZ, c44871L9k, 2));
                C24750yX.A0G(htz3, 0);
                Object objA01 = HTZ.A01(htz3, 36);
                if (!(objA01 instanceof String) || objA01 == null) {
                    objA01 = String.valueOf(HTZ.A01(htz3, 36));
                }
                if (c22873At5 != null) {
                    String strA0E = htz3.A0E();
                    boolean z = htz3.getBoolean(38, true);
                    String strA0F = htz3.A0F();
                    if (!C2IO.A03()) {
                        throw AnonymousClass001.A0T("scrollToIndexById cannot be called from a background thread.");
                    }
                    List list = ((AbstractC36820Hdo) c22873At5.A01).A03;
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            String id = ((C36825Hdu) list.get(i3)).A01.getId();
                            if (id == null || !id.equals(objA01)) {
                                i3++;
                            } else if (i3 >= 0) {
                                int iA02 = 0;
                                if (strA0F != null) {
                                    if (strA0F.endsWith("%")) {
                                        AbstractC36971HgL.A02("CollectionBinderUtils", "Offsets defined as a percentage value are not supported");
                                    } else {
                                        try {
                                            iA02 = (int) AbstractC22737Aql.A02(strA0F);
                                        } catch (C39712Ith unused4) {
                                            AbstractC36971HgL.A02("CollectionBinderUtils", "Error parsing offset when scrolling to index");
                                        }
                                    }
                                }
                                C22872At4 c22872At4 = c22873At5.A02;
                                RecyclerView recyclerView = c22872At4.A07;
                                if (recyclerView == null) {
                                    c22872At4.A00 = i3;
                                    if (strA0E == null) {
                                        strA0E = "";
                                    }
                                    c22872At4.A09 = strA0E;
                                    c22872At4.A03 = iA02;
                                    c22872At4.A0C = z;
                                    return null;
                                }
                                if (c22873At5.A00 == null) {
                                    AnonymousClass673 anonymousClass673 = new AnonymousClass673(recyclerView.getContext());
                                    anonymousClass673.A00 = 0;
                                    anonymousClass673.A03 = true;
                                    anonymousClass673.A01 = 0;
                                    c22873At5.A00 = anonymousClass673;
                                }
                                AbstractC36968HgI abstractC36968HgI = c22873At5.A07;
                                C7YY c7yy = (abstractC36968HgI == null || iA02 == 0 || (num = c22873At5.A09) == null || strA0E == null || !(QAQ.A00(num).equalsIgnoreCase(strA0E) ^ true)) ? null : new C7YY(c22872At4.A07, abstractC36968HgI, c22873At5.A00);
                                AnonymousClass673 anonymousClass6732 = c22873At5.A00;
                                anonymousClass6732.A02 = c7yy;
                                anonymousClass6732.A0D(strA0E);
                                anonymousClass6732.A00 = iA02;
                                anonymousClass6732.A03 = z;
                                ((C4O7) anonymousClass6732).A00 = i3;
                                AbstractC882949k abstractC882949k = c22872At4.A07.A0K;
                                if (abstractC882949k != null) {
                                    abstractC882949k.A11(anonymousClass6732);
                                    return null;
                                }
                            }
                        }
                    }
                }
                return null;
            case 18291:
                return AbstractC33498Fqc.A00.getValue();
            case 18294:
                return NEX.A01.A00(c36624HaZ, c44871L9k);
            case 18320:
                Object objA022 = c44871L9k.A02(0);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) objA022;
                boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(1));
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (zA01) {
                    AbstractC36971HgL.A01(c118825ig5, "bk.action.errorreporting.ReportError", str2, null, 0, true);
                    return null;
                }
                AbstractC36971HgL.A00(c118825ig5, "bk.action.errorreporting.ReportError", str2, null);
                return null;
            case 18325:
                Object obj4 = c44871L9k.A00.get(0);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type com.instagram.common.bloks.BloksParseResult");
                HYD hyd = (HYD) obj4;
                C118825ig c118825igA0A = A0A(c36624HaZ, c44871L9k, 1);
                HYL.A04(c118825igA0A).A0B(hyd, null);
                HTZ htz4 = hyd.A02;
                if (htz4 != null) {
                    HTZ htzA0D = A0D(c118825igA0A, c36624HaZ, htz4);
                    C24750yX.A0C(htzA0D);
                    C36597Ha8.A03(htzA0D, c118825igA0A).A06();
                    return null;
                }
                return null;
            case 18362:
                List list2 = c44871L9k.A00;
                String str3 = (String) list2.get(0);
                boolean zA012 = AbstractC36841HeB.A01(c44871L9k.A01());
                String str4 = (String) list2.get(2);
                String str5 = (String) list2.get(3);
                Map map = (Map) list2.get(4);
                if (str3 != null && (c118825ig = c36624HaZ.A03) != null && (context = c118825ig.A00) != null) {
                    JYE jye = (JYE) C28231Dh.A01(context, 115275);
                    C40813JTo c40813JTo = jye.A04;
                    NP2 np2 = c40813JTo != null ? (NP2) C273418w.A0D(c40813JTo.A02) : null;
                    if (zA012) {
                        C24750yX.A0K(str4, "null cannot be cast to non-null type kotlin.String");
                        C24750yX.A0K(str5, "null cannot be cast to non-null type kotlin.String");
                        jye.A02(str3, str4, str5);
                        return null;
                    }
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    if (map != null) {
                        try {
                            jSONObjectA15 = new JSONObject(map);
                        } catch (JSONException e) {
                            if (np2 != null) {
                                NP2.A04(np2, "Error parsing payload in BK Handle Promise Action", e);
                            }
                        }
                    }
                    jye.A01(str3, jSONObjectA15);
                    return null;
                }
                return null;
            case 18374:
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) objA023;
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 != null) {
                    Context context4 = c118825ig6.A00;
                    C24750yX.A0C(context4);
                    ((C137366cA) C272118f.A01(66230)).A07(context4, C0C4.A04(str6), CallerContext.A0C("BKBloksActionFbSaveImageToGalleryImpl", AbstractC22351AkC.A00(76)), ((C51p) AbstractC272018e.A05(49243)).A00(context4));
                    return null;
                }
                return null;
            case 18390:
                NFL nfl = (NFL) C273318u.A05(AbstractC44953LDy.A01(c36624HaZ).A00, 131544);
                String str7 = (String) c44871L9k.A02(0);
                Number number = (Number) c44871L9k.A02(1);
                List list3 = c44871L9k.A00;
                Number number2 = (Number) list3.get(2);
                String str8 = (String) list3.get(3);
                Number number3 = (Number) list3.get(4);
                C24750yX.A0F(number);
                return nfl.A06.A04(str7, new NDD((number2 == null || number3 == null || str8 == null) ? null : new C48120Mu5(number2.intValue(), str8, number3.longValue()), number.intValue())).A00;
            case 18438:
                List list4 = c44871L9k.A00;
                list4.get(0);
                list4.get(1);
                return null;
            case 18458:
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 != null) {
                    Context context5 = c118825ig7.A00;
                    C24750yX.A0C(context5);
                    ComponentCallbacks2 componentCallbacks2A07 = AbstractC44812L6r.A07(context5);
                    if (componentCallbacks2A07 != null && (componentCallbacks2A07 instanceof OS9)) {
                        QuicksilverActivity quicksilverActivity = (QuicksilverActivity) ((OS9) componentCallbacks2A07);
                        QuicksilverActivity.A1M(quicksilverActivity);
                        QuicksilverActivity.A1N(quicksilverActivity, AnonymousClass001.A0K());
                        return null;
                    }
                }
                return null;
            case 19991:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.String");
                MGK mgkA08 = A08((String) objA024);
                Object objA025 = c44871L9k.A02(1);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.String");
                String str9 = (String) objA025;
                C47829Mow c47829Mow = (C47829Mow) AbstractC272018e.A05(131712);
                synchronized (NMy.A00) {
                    C24750yX.A0G(mgkA08, 0);
                    C24750yX.A0G(str9, 1);
                    NL5.A00.A01(c47829Mow, C0RG.A00, C05A.A0E(), new C22410AlA(str9, mgkA08, 41));
                }
                return null;
            case 20046:
                C44894LAn c44894LAn = (C44894LAn) C272118f.A01(131267);
                int iIntValue = ((Number) c44871L9k.A02(0)).intValue();
                int iIntValue2 = ((Number) c44871L9k.A02(1)).intValue();
                int iIntValue3 = ((Number) c44871L9k.A02(2)).intValue();
                HTZ htz5 = (HTZ) c44871L9k.A00.get(3);
                if (htz5 != null && HTZ.A01(htz5, 35) != null && htz5.getBoolean(35, false)) {
                    synchronized (c44894LAn) {
                        c44894LAn.A01.remove(Integer.valueOf(iIntValue));
                    }
                }
                ((QuickPerformanceLogger) c44894LAn.A00.get()).markerEnd(iIntValue, iIntValue2, (short) iIntValue3);
                return null;
            case 20087:
                if (c36624HaZ.A0A == C0RG.A00) {
                    throw AnonymousClass001.A0P("Cannot read ref value during bind");
                }
                Object objA026 = c44871L9k.A02(0);
                if (!(objA026 instanceof C46774MPg)) {
                    throw AnonymousClass001.A0L("Argument 0 must be a BloksRef");
                }
                C2IO.A02("Ref value can only be read from the main thread");
                return ((C46774MPg) objA026).A00;
            case 20088:
                if (c36624HaZ.A0A == C0RG.A00) {
                    throw AnonymousClass001.A0P("Cannot write to ref value during bind");
                }
                List list5 = c44871L9k.A00;
                Object obj5 = list5.get(0);
                if (!(obj5 instanceof C46774MPg)) {
                    throw AnonymousClass001.A0L("Argument 0 must be a BloksRef");
                }
                C2IO.A02("Ref value can only be written from the main thread");
                ((C46774MPg) obj5).A00 = list5.get(1);
                return C0Es.A00;
            case 23332:
                int i4 = 0;
                Object objA027 = c44871L9k.A02(0);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.String");
                String str10 = (String) objA027;
                Object objA028 = c44871L9k.A02(1);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue4 = ((Number) objA028).intValue();
                if (iIntValue4 <= 0) {
                    throw AnonymousClass001.A0L("Length must be greater than 0");
                }
                ArrayList arrayListA0u = AnonymousClass001.A0u(iIntValue4);
                do {
                    C08020Dh c08020Dh = AbstractC08010Dg.A00;
                    C24750yX.A0G(str10, 0);
                    C24750yX.A0G(c08020Dh, 1);
                    int length = str10.length();
                    if (length == 0) {
                        throw new NoSuchElementException(AnonymousClass000.A00(34));
                    }
                    arrayListA0u.add(Character.valueOf(str10.charAt(c08020Dh.A05(length))));
                    i4++;
                } while (i4 < iIntValue4);
                return AbstractC12100Xa.A0b("", "", "", arrayListA0u, null, -1);
            default:
                return A1f(c36624HaZ, c44871L9k, i);
        }
    }

    public static Object A1r(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        Context context;
        CharSequence charSequenceA01;
        Context context2;
        C44961LEk c44961LEkA00;
        InterfaceC44543KyP interfaceC44543KyPA0C;
        String str;
        C46090Lpv c46090Lpv = null;
        switch (i) {
            case 17864:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                C48251My1 c48251My1 = (C48251My1) C272118f.A01(132345);
                List list = c44871L9k.A00;
                Object obj = list.get(0);
                C24750yX.A0C(obj);
                Object obj2 = list.get(1);
                C24750yX.A0C(obj2);
                C36894Hf4 c36894Hf4 = (C36894Hf4) HYL.A06((HTZ) obj, (C118825ig) obj2);
                String string = (c36894Hf4 == null || (charSequenceA01 = c36894Hf4.A01()) == null) ? null : charSequenceA01.toString();
                MQZ mqz = c48251My1.A00;
                if (mqz == null) {
                    MQZ mqz2 = new MQZ();
                    mqz2.A01 = string;
                    mqz2.A00 = null;
                    c48251My1.A00 = mqz2;
                } else {
                    mqz.A01 = string;
                }
                ((CredentialManagerSaveHelper) AbstractC93744aC.A0c(abstractC36523HXaA01.A00, 1, 132396)).A01.A01 = string;
                return string;
            case 17865:
                return MNQ.A00 ? "true" : "false";
            case 17872:
                return A1W(c36624HaZ, c44871L9k);
            case 17891:
                AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA00 = C273318u.A00(131833);
                List list2 = c44871L9k.A00;
                Object obj3 = list2.get(0);
                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.String");
                Object obj4 = list2.get(1);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Number) obj4).intValue();
                for (MJG mjg : MJG.values()) {
                    if (C24750yX.areEqual(mjg.name, obj3)) {
                        ((N27) C273418w.A0D(c273418wA00)).A01(mjg, iIntValue);
                        return null;
                    }
                }
                return null;
            case 17892:
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) objA02;
                Object objA022 = c44871L9k.A02(1);
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(2)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) c44871L9k.A02(3)).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig != null) {
                    return A2G(interfaceC44543KyP, c36624HaZ, objA022, interfaceC44543KyP2, str2, c118825ig);
                }
                throw AnonymousClass001.A0O();
            case 17896:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                String str3 = (String) c44871L9k.A02(0);
                Context context3 = abstractC36523HXaA012.A00;
                AbstractC272018e.A05(147721);
                C24750yX.A0G(str3, 1);
                Activity activityA00 = AbstractC460220k.A00(context3);
                Intent intentA1C = AccountLoginActivity.A1C(context3, null, null, false);
                intentA1C.putExtra("bloks_redirect_to_2fa", true);
                intentA1C.putExtra("2fa_checkpoints_payload_error", str3);
                intentA1C.putExtra("TwoFA", false);
                AbstractC10200Or.A06(activityA00, intentA1C, 2210);
                return null;
            case 17898:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                String str4 = (String) c44871L9k.A02(1);
                Context context4 = abstractC36523HXaA013.A00;
                AbstractC272018e.A05(147721);
                C24750yX.A0G(str4, 1);
                Activity activityA002 = AbstractC460220k.A00(context4);
                Intent intentA1C2 = AccountLoginActivity.A1C(context4, null, null, false);
                intentA1C2.putExtra("bloks_redirect_to_2fa", true);
                intentA1C2.putExtra("2fa_checkpoints_payload_error", str4);
                intentA1C2.putExtra("TwoFA", true);
                AbstractC10200Or.A06(activityA002, intentA1C2, 2210);
                return null;
            case 17909:
                return A1Z(c36624HaZ, c44871L9k);
            case 17923:
                MNQ.A00 = AbstractC36841HeB.A01(c44871L9k.A02(1));
                return null;
            case 17927:
                Object obj5 = c44871L9k.A00.get(0);
                C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                C273418w c273418wA002 = C273518x.A00(65663);
                if (!zBooleanValue) {
                    return null;
                }
                C48c c48cPutBoolean = C273418w.A0A(c273418wA002).putBoolean(C1YC.A0j, true).putBoolean(C1DM.A3k, false);
                c48cPutBoolean.Co4(C1DM.A7S);
                c48cPutBoolean.Co4(C1DM.A2w);
                c48cPutBoolean.commitImmediately();
                return null;
            case 17937:
                String str5 = (String) c44871L9k.A00.get(0);
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) objA01;
                InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A02(2)).A00;
                C24750yX.A0C(interfaceC44543KyP3);
                if (c36624HaZ.A03 == null) {
                    return null;
                }
                return A1y(c36624HaZ, interfaceC44543KyP3, str6, str5);
            case 17938:
                InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                InterfaceC44543KyP interfaceC44543KyP5 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP5);
                new GKK(null, null, (HML) AbstractC272018e.A05(289), (C19870op) C273318u.A00(287).A00.get(), (C19050nQ) C273318u.A00(288).A00.get(), (ScheduledExecutorService) C272118f.A01(16431), 112).A01(new C42367K4v(new Handler(Looper.getMainLooper()), c36624HaZ, interfaceC44543KyP4, interfaceC44543KyP5));
                return null;
            case 17940:
                Object obj6 = c44871L9k.A00.get(0);
                C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.String");
                return ((NF7) AbstractC272018e.A05(132355)).A01((String) obj6);
            case 17948:
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null || (context = c118825ig2.A00) == null) {
                    return C18N.A0g();
                }
                AbstractC47265MfE.A00(context, true);
                return null;
            case 17960:
                return A0R();
            case 17967:
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Number");
                return Integer.valueOf(A00(((Number) objA023).longValue(), new Date().getTime() / 1000));
            case 17974:
                AbstractC36523HXa abstractC36523HXaA014 = AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA003 = C273318u.A00(672);
                if ((!((C4MQ) C273518x.A00(131090).A00.get()).Ac4(18303183520543413L)) && (abstractC36523HXaA014 instanceof LD7)) {
                    FragmentActivity activity = ((LD7) abstractC36523HXaA014).A01.getActivity();
                    C24750yX.A0K(activity, "null cannot be cast to non-null type com.facebook.bloks.messenger.activity.MSGBloksActivity");
                    if (activity != null) {
                        ((HTL) C273418w.A0D(c273418wA003)).A0G(activity, C0RG.A0j).A01.A00("delete_caa_credential");
                        return null;
                    }
                }
                return null;
            case 17975:
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 != null) {
                    Context context5 = c118825ig3.A00;
                    C24750yX.A0C(context5);
                    Activity activityA04 = C0DE.A04(context5);
                    if (activityA04 != null) {
                        activityA04.finishAffinity();
                        return null;
                    }
                }
                return null;
            case 17978:
                AbstractC36523HXa abstractC36523HXaA015 = AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA01 = C273318u.A01(abstractC36523HXaA015.A00, 115613);
                InterfaceC44543KyP interfaceC44543KyP6 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP6);
                C24750yX.A0C(((LDQ) c44871L9k.A02(2)).A00);
                AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A0N), new C29051DmD(new HashMap(), interfaceC44543KyP6, abstractC36523HXaA015, c273418wA01, c36624HaZ, (String) c44871L9k.A02(3), null, 2), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 2);
                return null;
            case 17980:
                AbstractC36523HXa abstractC36523HXaA016 = AbstractC44953LDy.A01(c36624HaZ);
                List list3 = c44871L9k.A00;
                if (list3.size() != 0) {
                    if (((C4MQ) C273518x.A00(131090).A00.get()).Ac4(18303174930608819L)) {
                        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                        c36443HSzA0Y.A04("failure", 0);
                        c36443HSzA0Y.A03(null);
                        c36443HSzA0Y.A04(null, 2);
                        c36443HSzA0Y.A04(null, 3);
                        c36443HSzA0Y.A04(null, 4);
                        AbstractC36680HbT.A00(c36624HaZ, AbstractC44810L6p.A0a(c36443HSzA0Y, null, 5), LDQ.A00(c44871L9k, 0));
                    }
                    CredentialManagerGatingHelper credentialManagerGatingHelper = (CredentialManagerGatingHelper) C272118f.A01(132395);
                    if (credentialManagerGatingHelper.isInCredentialManagerHoldoutM4A() || credentialManagerGatingHelper.shouldDebounce()) {
                        C36443HSz c36443HSzA0Y2 = AbstractC44810L6p.A0Y();
                        c36443HSzA0Y2.A04("failure", 0);
                        c36443HSzA0Y2.A03(null);
                        c36443HSzA0Y2.A04(null, 2);
                        c36443HSzA0Y2.A04(null, 3);
                        c36443HSzA0Y2.A04(null, 4);
                        AbstractC36680HbT.A00(c36624HaZ, AbstractC44810L6p.A0a(c36443HSzA0Y2, null, 5), LDQ.A00(c44871L9k, 0));
                        return null;
                    }
                    Object obj7 = list3.get(0);
                    if (obj7 != null && (abstractC36523HXaA016 instanceof LD7)) {
                        FragmentActivity activity2 = ((LD7) abstractC36523HXaA016).A01.getActivity();
                        C24750yX.A0K(activity2, "null cannot be cast to non-null type com.facebook.bloks.messenger.activity.MSGBloksActivity");
                        if (activity2 != null) {
                            InterfaceC44543KyP interfaceC44543KyP7 = ((LDQ) obj7).A00;
                            C24750yX.A0C(interfaceC44543KyP7);
                            C44956LEd c44956LEd = new C44956LEd(abstractC36523HXaA016, c36624HaZ, interfaceC44543KyP7);
                            Context context6 = abstractC36523HXaA016.A00;
                            CredentialManagerFetchHelper credentialManagerFetchHelper = (CredentialManagerFetchHelper) C28231Dh.A01(context6, 132397);
                            List listSingletonList = Collections.singletonList("password");
                            C24750yX.A0C(listSingletonList);
                            credentialManagerFetchHelper.initCredentialManagerFetch(context6, c44956LEd, listSingletonList, false);
                            return null;
                        }
                    }
                }
                return null;
            case 17982:
                AbstractC36523HXa abstractC36523HXaA017 = AbstractC44953LDy.A01(c36624HaZ);
                TreeSet treeSet = new TreeSet();
                AccountManager accountManager = AccountManager.get(abstractC36523HXaA017.A00);
                C24750yX.A0C(accountManager);
                Account[] accounts = accountManager.getAccounts();
                if (accounts != null) {
                    for (Account account : accounts) {
                        if (C18O.A1V(account.name, Patterns.EMAIL_ADDRESS)) {
                            treeSet.add(account.name);
                        }
                    }
                }
                return AnonymousClass001.A0v(treeSet);
            case 17985:
                C272118f.A01(16469);
                return Locale.getDefault().toString();
            case 17993:
                Object systemService = AbstractC44953LDy.A01(c36624HaZ).A00.getSystemService("phone");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                return ((TelephonyManager) systemService).getNetworkCountryIso();
            case 17995:
                Object systemService2 = AbstractC44953LDy.A01(c36624HaZ).A00.getSystemService("phone");
                C24750yX.A0K(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                return ((TelephonyManager) systemService2).getSimCountryIso();
            case 17998:
                return C30851Pw.A00((C30851Pw) C272118f.A01(114698)).A01;
            case 18001:
                AbstractC36523HXa abstractC36523HXaA018 = AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA004 = C273318u.A00(672);
                if ((!((C4MQ) C273518x.A00(131090).A00.get()).Ac4(18303166340674225L)) && (abstractC36523HXaA018 instanceof LD7)) {
                    FragmentActivity activity3 = ((LD7) abstractC36523HXaA018).A01.getActivity();
                    C24750yX.A0K(activity3, "null cannot be cast to non-null type com.facebook.bloks.messenger.activity.MSGBloksActivity");
                    if (activity3 != null) {
                        ((HTL) C273418w.A0D(c273418wA004)).A0G(activity3, C0RG.A0j).A01.A00("delete_caa_credential");
                        return null;
                    }
                }
                return null;
            case 18004:
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                long jCurrentTimeMillis = System.currentTimeMillis();
                C28051Cd c28051Cd = AbstractC37941kT.A0F;
                if (jCurrentTimeMillis - fbSharedPreferences.AxM(c28051Cd, 0L) < 600000) {
                    return null;
                }
                C48c c48cEdit = fbSharedPreferences.edit();
                c48cEdit.CkB(c28051Cd, jCurrentTimeMillis);
                c48cEdit.commitImmediately();
                AbstractC22354AkF.A1X(fbSharedPreferences.edit(), AbstractC37941kT.A07, true);
                C28051Cd c28051Cd2 = AbstractC37941kT.A0G;
                int iA05 = C18N.A05(fbSharedPreferences, c28051Cd2) + 1;
                C48c c48cEdit2 = fbSharedPreferences.edit();
                c48cEdit2.Ck8(c28051Cd2, iA05);
                c48cEdit2.commitImmediately();
                return null;
            case 18006:
                FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) C272118f.A01(65663);
                C28051Cd c28051Cd3 = AbstractC37941kT.A07;
                if (fbSharedPreferences2.Ac7(c28051Cd3, false)) {
                    C28051Cd c28051Cd4 = AbstractC37941kT.A0G;
                    int iAtr = fbSharedPreferences2.Atr(c28051Cd4, 0) - 1;
                    C48c c48cEdit3 = fbSharedPreferences2.edit();
                    c48cEdit3.Ck8(c28051Cd4, iAtr);
                    c48cEdit3.commitImmediately();
                }
                AbstractC22354AkF.A1X(fbSharedPreferences2.edit(), c28051Cd3, false);
                return null;
            case 18008:
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 == null) {
                    return null;
                }
                Context context7 = c118825ig4.A00;
                C24750yX.A0C(context7);
                Activity activityA003 = LBN.A00(context7);
                if (activityA003 == null) {
                    return null;
                }
                Intent intentA1C3 = AccountLoginActivity.A1C(context7, null, null, false);
                intentA1C3.putExtra("bloks_redirect_to_native_login_flow", true);
                activityA003.finish();
                AbstractC10200Or.A06(activityA003, intentA1C3, 2210);
                return null;
            case 18009:
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 == null) {
                    return null;
                }
                Context context8 = c118825ig5.A00;
                C24750yX.A0C(context8);
                ((C37931kS) AbstractC272018e.A07(context8, 16682)).A04(context8, AbstractC93764aE.A08(context8), null, C0RG.A00, "", "", 2, false, false);
                return null;
            case 18010:
                Object objA024 = c44871L9k.A02(0);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.String");
                boolean zA01 = AbstractC36841HeB.A01(c44871L9k.A02(1));
                C48c c48cPutBoolean2 = ((FbSharedPreferences) C272118f.A01(65663)).edit().putBoolean(C1YC.A0s, true);
                c48cPutBoolean2.CkF(C1YC.A14, (String) objA024);
                c48cPutBoolean2.putBoolean(C1YC.A0Q, zA01).commitImmediately();
                return null;
            case 18013:
                Object objA012 = c44871L9k.A01();
                C24750yX.A0K(objA012, "null cannot be cast to non-null type kotlin.String");
                String str7 = (String) objA012;
                InterfaceC44543KyP interfaceC44543KyP8 = ((LDQ) c44871L9k.A02(3)).A00;
                C24750yX.A0C(interfaceC44543KyP8);
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 != null) {
                    return A1I(c36624HaZ, c118825ig6, interfaceC44543KyP8, str7);
                }
                return null;
            case 18016:
                List list4 = c44871L9k.A00;
                if (list4.size() != 0) {
                    C4Cr c4Cr = (C4Cr) C272118f.A01(82125);
                    FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                    String strA0i = AbstractC44811L6q.A0i(list4, 0);
                    C48c c48cEdit4 = fbSharedPreferencesA0W.edit();
                    c48cEdit4.CkF(C1D9.A00, strA0i);
                    c48cEdit4.commitImmediately();
                    c4Cr.A01(strA0i);
                    C118825ig c118825ig7 = c36624HaZ.A03;
                    if (c118825ig7 != null) {
                        Context context9 = c118825ig7.A00;
                        C24750yX.A0C(context9);
                        Activity activityA004 = LBN.A00(context9);
                        if (activityA004 != null) {
                            AbstractC10200Or.A06(activityA004, AccountLoginActivity.A1C(context9, null, null, false), 2210);
                            return null;
                        }
                    }
                }
                return null;
            case 18021:
                InterfaceC44543KyP interfaceC44543KyP9 = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP9);
                int iAtr2 = ((FbSharedPreferences) C272118f.A01(65663)).Atr(AbstractC37941kT.A0G, 0);
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A04(Integer.valueOf(iAtr2), 0);
                AbstractC36680HbT.A00(c36624HaZ, c36443HSz.A01(), interfaceC44543KyP9);
                return null;
            case 18028:
                return A0N(c36624HaZ, c44871L9k);
            case 18029:
                C118825ig c118825ig8 = c36624HaZ.A03;
                if (c118825ig8 == null || (context2 = c118825ig8.A00) == null) {
                    return false;
                }
                Object objA025 = c44871L9k.A02(0);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz = (HTZ) objA025;
                if (16951 != htz.A05) {
                    C18960nH.A0E("BKBloksActionCaaPasskeyUsePasskeyImpl", "Invalid options");
                    return null;
                }
                String string2 = htz.getString(42);
                if (string2 == null) {
                    string2 = "{}";
                }
                JSONObject jSONObject = new JSONObject(string2);
                String strA0I = htz.A0I();
                if (strA0I != null || (jSONObject.has("rp") && (strA0I = jSONObject.getJSONObject("rp").getString("id")) != null)) {
                    String strA0G = htz.A0G();
                    if (strA0G != null || (strA0G = jSONObject.optString("challenge")) != null) {
                        boolean z = htz.getBoolean(43, false);
                        boolean z2 = htz.getBoolean(45, false);
                        String string3 = htz.getString(50);
                        if (string3 != null && (c44961LEkA00 = AbstractC44960LEj.A00(string3)) != null) {
                            c46090Lpv = new C46090Lpv(c44961LEkA00);
                        }
                        C44961LEk c44961LEk = PasskeyService.A08;
                        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(40);
                        InterfaceC44543KyP interfaceC44543KyPA0C2 = htz.A0C();
                        InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(44);
                        InterfaceC44543KyP interfaceC44543KyPAnO3 = htz.AnO(48);
                        Integer num = C0RG.A00;
                        return A1z(c36624HaZ, num, htz, c46090Lpv, z2, strA0I, strA0G, context2, interfaceC44543KyPAnO3, interfaceC44543KyPAnO2, interfaceC44543KyPA0C2, interfaceC44543KyPAnO, num.intValue(), z);
                    }
                    interfaceC44543KyPA0C = htz.A0C();
                    str = "challenge";
                } else {
                    interfaceC44543KyPA0C = htz.A0C();
                    str = "rpid";
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append('\'');
                sbA0k.append(str);
                String strA0e = AnonymousClass001.A0e("' parameter is missing", sbA0k);
                if (interfaceC44543KyPA0C != null) {
                    AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyPA0C, strA0e);
                    return null;
                }
                C18960nH.A0E("PasskeyUtil", strA0e);
                return null;
            default:
                return A1o(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:407:0x0566  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1s(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        JP0 jp0;
        int iA00;
        String strA00;
        String str;
        Object obj;
        String str2;
        C36738HcQ c36738HcQ;
        Context context;
        String str3;
        int iMin;
        ArrayList arrayList;
        InterfaceC44543KyP interfaceC44543KyPA0A;
        InterfaceC44543KyP interfaceC44543KyPA0B;
        switch (i) {
            case 17550:
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig == null) {
                    return null;
                }
                Object objA00 = c44871L9k.A00();
                C24750yX.A0K(objA00, "null cannot be cast to non-null type android.animation.Animator");
                Object objA02 = c44871L9k.A02(1);
                AbstractC44810L6p.A1J(objA02);
                String str4 = (String) objA02;
                C36952Hg2 c36952Hg2 = C36952Hg2.A01;
                C36952Hg2.A06((Animator) objA00, c118825ig, str4);
                InterfaceC44570Kyq interfaceC44570Kyq = c36624HaZ.A02;
                c36952Hg2.A07(c118825ig, str4, interfaceC44570Kyq != null ? interfaceC44570Kyq.AxA() : null, true);
                return null;
            case 17551:
                return new PathInterpolator(((Number) c44871L9k.A02(0)).floatValue(), ((Number) c44871L9k.A02(1)).floatValue(), ((Number) c44871L9k.A02(2)).floatValue(), ((Number) c44871L9k.A02(3)).floatValue());
            case 17553:
                Animator animator = (Animator) c44871L9k.A00.get(0);
                if (animator == null) {
                    return null;
                }
                animator.cancel();
                return null;
            case 17554:
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(0)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                Object objA022 = c44871L9k.A02(2);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue = ((Number) objA022).floatValue();
                Object objA023 = c44871L9k.A02(3);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue2 = ((Number) objA023).floatValue();
                Object objA024 = c44871L9k.A02(4);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue3 = ((Number) objA024).floatValue();
                ValueAnimator valueAnimator = new ValueAnimator();
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A04(valueAnimator, 0);
                C44871L9k c44871L9kA01 = c36443HSz.A01();
                valueAnimator.addUpdateListener(new C42067Jus(0, c44871L9kA01, c36624HaZ, interfaceC44543KyP));
                valueAnimator.addListener(new C42049Jua(0, c44871L9kA01, c36624HaZ, interfaceC44543KyP2));
                valueAnimator.setInterpolator(new LinearInterpolator());
                valueAnimator.setFloatValues(fFloatValue, fFloatValue2);
                valueAnimator.setDuration((long) (fFloatValue3 * 1000.0f));
                return valueAnimator;
            case 17555:
                ValueAnimator valueAnimator2 = (ValueAnimator) c44871L9k.A00.get(0);
                if (valueAnimator2 == null) {
                    return null;
                }
                Object animatedValue = valueAnimator2.getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                return animatedValue;
            case 17559:
                ValueAnimator valueAnimator3 = (ValueAnimator) c44871L9k.A00.get(0);
                Object objA025 = c44871L9k.A02(1);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue4 = ((Number) objA025).floatValue();
                Object objA026 = c44871L9k.A02(2);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue5 = ((Number) objA026).floatValue();
                if (valueAnimator3 == null) {
                    return null;
                }
                valueAnimator3.setFloatValues(AbstractC22361AkM.A00(valueAnimator3), fFloatValue4);
                valueAnimator3.setDuration((long) (fFloatValue5 * 1000.0f));
                C0ID.A00(valueAnimator3);
                return null;
            case 17560:
                Animator animator2 = (Animator) c44871L9k.A00.get(0);
                if (animator2 == null) {
                    return null;
                }
                C0ID.A00(animator2);
                return null;
            case 17571:
                List list = c44871L9k.A00;
                obj = list.get(0);
                str2 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>";
                if (obj != null) {
                    Collection collection = (Collection) obj;
                    obj = list.get(1);
                    if (obj != null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(collection);
                        arrayList2.addAll((Collection) obj);
                        return arrayList2;
                    }
                }
                C24750yX.A0K(obj, str2);
                throw C0RU.createAndThrow();
            case 17573:
                obj = c44871L9k.A00.get(0);
                str2 = "null cannot be cast to non-null type java.util.List<kotlin.Any>";
                if (obj != null) {
                    List list2 = (List) obj;
                    InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A02(1)).A00;
                    C24750yX.A0C(interfaceC44543KyP3);
                    arrayList = new ArrayList();
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Object obj2 = list2.get(i2);
                        C36443HSz c36443HSz2 = new C36443HSz();
                        c36443HSz2.A04(obj2, 0);
                        Object objA002 = AbstractC36680HbT.A00(c36624HaZ, c36443HSz2.A01(), interfaceC44543KyP3);
                        if (!(objA002 instanceof Number) && !(objA002 instanceof Boolean)) {
                            AbstractC36971HgL.A02(AbstractC56223RyW.A00(99), "Got non-boolean result while evaluating filter predicate");
                            return null;
                        }
                        if (AbstractC36841HeB.A01(objA002)) {
                            arrayList.add(obj2);
                        }
                    }
                    return arrayList;
                }
                C24750yX.A0K(obj, str2);
                throw C0RU.createAndThrow();
            case 17575:
                Object objA027 = c44871L9k.A02(0);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type java.util.List<kotlin.Any>");
                List list3 = (List) objA027;
                InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                int size2 = list3.size();
                iA00 = 0;
                while (iA00 < size2) {
                    Object objA003 = AbstractC36680HbT.A00(c36624HaZ, AbstractC44812L6r.A0w(list3.get(iA00)), interfaceC44543KyP4);
                    if (!(objA003 instanceof Number) && !(objA003 instanceof Boolean)) {
                        strA00 = AbstractC56223RyW.A00(100);
                        str = "Got non-boolean result while evaluating FindIndex predicate";
                        AbstractC36971HgL.A02(strA00, str);
                        return Integer.valueOf(iA00);
                    }
                    if (AbstractC36841HeB.A01(objA003)) {
                        return Integer.valueOf(iA00);
                    }
                    iA00++;
                }
                return Integer.valueOf(iA00);
            case 17581:
                List list4 = (List) c44871L9k.A00.get(0);
                InterfaceC44543KyP interfaceC44543KyP5 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP5);
                if (list4 == null) {
                    return Collections.EMPTY_LIST;
                }
                arrayList = new ArrayList(list4.size());
                int size3 = list4.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    C36443HSz c36443HSz3 = new C36443HSz();
                    c36443HSz3.A04(Integer.valueOf(i3), 0);
                    c36443HSz3.A04(list4.get(i3), 1);
                    arrayList.add(AbstractC36680HbT.A00(c36624HaZ, c36443HSz3.A01(), interfaceC44543KyP5));
                }
                return arrayList;
            case 17589:
                Object objA028 = c44871L9k.A02(0);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type java.util.List<kotlin.Any>");
                List list5 = (List) objA028;
                Object objA029 = c44871L9k.A02(1);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue = ((Number) objA029).intValue();
                Number number = (Number) c44871L9k.A00.get(2);
                if (iIntValue >= 0 && iIntValue < list5.size()) {
                    if (number == null) {
                        iMin = list5.size();
                    } else if (number.intValue() < 0) {
                        str3 = "argument length cannot be negative";
                    } else {
                        iMin = Math.min(number.intValue() + iIntValue, list5.size());
                    }
                    return list5.subList(iIntValue, iMin);
                }
                str3 = "argument offset is out of bounds";
                AbstractC36971HgL.A02("bk.action.array.Slice", str3);
                return null;
            case 17590:
                Collection collection2 = (Collection) c44871L9k.A02(0);
                InterfaceC44543KyP interfaceC44543KyP6 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP6);
                ArrayList arrayList3 = new ArrayList(collection2);
                Collections.sort(arrayList3, new C22903Atb(interfaceC44543KyP6, c36624HaZ, 1));
                return arrayList3;
            case 17601:
                return AbstractC41159Jd9.A00();
            case 17602:
                return AbstractC41160JdA.A00(c44871L9k);
            case 17605:
                return N7O.A00();
            case 17606:
                return A24(c44871L9k);
            case 17612:
                return N7P.A00();
            case 17614:
                return A25(c44871L9k);
            case 17628:
                Object objA004 = c44871L9k.A00();
                C24750yX.A0K(objA004, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz = (HTZ) objA004;
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HashMap map = new HashMap();
                C118825ig c118825ig2 = c36624HaZ.A03;
                View viewA05 = ((HTZ) objA01).A05(c118825ig2);
                if (viewA05 != null) {
                    return A0a(viewA05, c118825ig2, htz, map);
                }
                map.put("error", "child_view_not_found");
                return map;
            case 17629:
                Object objA005 = c44871L9k.A00();
                C24750yX.A0K(objA005, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz2 = (HTZ) objA005;
                Object objA012 = c44871L9k.A01();
                C24750yX.A0K(objA012, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz3 = (HTZ) objA012;
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 != null) {
                    return A15(c118825ig3, htz2, htz3, c44871L9k);
                }
                throw AnonymousClass001.A0T("Failed to obtain bloks context");
            case 17639:
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 != null && (context = c118825ig4.A00) != null) {
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(AbstractC93764aE.A08(context), 69396);
                    Object objA0210 = c44871L9k.A02(0);
                    C24750yX.A0K(objA0210, "null cannot be cast to non-null type kotlin.Number");
                    long jA07 = AnonymousClass001.A07(objA0210);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    if (!interfaceExecutorC879147rA0P.CtE(new LBQ(15, jA07, mailboxFeature, mailboxFutureImplA04))) {
                        mailboxFutureImplA04.cancel(false);
                        return null;
                    }
                }
                return null;
            case 17640:
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 != null) {
                    return A1C(c118825ig5, c44871L9k);
                }
                return null;
            case 17654:
                String strA002 = AbstractC36964HgE.A00(c44871L9k.A02(0));
                Object obj3 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.component.base.BloksModel>");
                HYL.A04(A0A(c36624HaZ, c44871L9k, 2)).A0E(new C36941Hfr(strA002), new C39377Iny(obj3, 1));
                return null;
            case 17655:
                String strA003 = AbstractC36964HgE.A00(c44871L9k.A02(0));
                Object obj4 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.BloksParseResult>");
                HYP hypA04 = HYL.A04(A0A(c36624HaZ, c44871L9k, 2));
                hypA04.A0E(new C36941Hfr(strA003), new C39377Iny(A2T(hypA04, (List) obj4), 1));
                return null;
            case 17659:
                String str5 = (String) c44871L9k.A00();
                Object objA0211 = c44871L9k.A02(1);
                C24750yX.A0K(objA0211, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
                Map map2 = (Map) objA0211;
                HTZ htz4 = (HTZ) c44871L9k.A00.get(2);
                C118825ig c118825ig6 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig6, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) c118825ig6.A02;
                if (htz4 != null) {
                    interfaceC44543KyPA0A = htz4.A0A();
                    interfaceC44543KyPA0B = htz4.A0B();
                } else {
                    interfaceC44543KyPA0A = null;
                    interfaceC44543KyPA0B = null;
                }
                Map mapA2U = A2U(c36624HaZ, htz4, 40);
                C24750yX.A0K(mapA2U, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, java.lang.Object>");
                Map mapA02 = LDT.A02(map2);
                if (mapA02 == null) {
                    mapA02 = C05A.A0E();
                }
                C24750yX.A0F(str5);
                LEO leo = new LEO(str5, mapA02, true);
                Context context2 = abstractC36523HXa.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context2, 65552);
                FbUserSession fbUserSession = C19p.A07;
                ((LEM) C272118f.A01(131715)).A02(context2, C1BN.A06(interfaceC90234Iy), new LEP(c36624HaZ, interfaceC44543KyPA0A, interfaceC44543KyPA0B, mapA2U), leo);
                return null;
            case 17665:
                List list6 = c44871L9k.A00;
                Object obj5 = list6.get(0);
                C24750yX.A0K(obj5, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Object obj6 = list6.get(1);
                C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.Number");
                return ((HTZ) obj5).A0J().get(((Number) obj6).intValue());
            case 17666:
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 == null || (c36738HcQ = (C36738HcQ) c118825ig7.A00(R.id._name_removed__res_0x7f0b0237)) == null) {
                    return null;
                }
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 0);
                C36731HcJ c36731HcJ = c36738HcQ.A06;
                c36731HcJ.A02.A04(num);
                c36731HcJ.A03.A04(num);
                return null;
            case 17696:
                obj = c44871L9k.A00.get(0);
                str2 = "null cannot be cast to non-null type kotlin.String";
                if (obj != null) {
                    return new LDQ(AbstractC36699Hbm.A01(c36624HaZ, (String) obj));
                }
                C24750yX.A0K(obj, str2);
                throw C0RU.createAndThrow();
            case 17705:
                obj = c44871L9k.A00.get(0);
                str2 = "null cannot be cast to non-null type kotlin.String";
                if (obj != null) {
                    return AbstractC36699Hbm.A02(c36624HaZ, (String) obj, true);
                }
                C24750yX.A0K(obj, str2);
                throw C0RU.createAndThrow();
            case 17707:
                List list7 = c44871L9k.A00;
                obj = list7.get(0);
                str2 = "null cannot be cast to non-null type kotlin.String";
                if (obj != null) {
                    String str6 = (String) obj;
                    obj = list7.get(1);
                    str2 = "null cannot be cast to non-null type kotlin.Number";
                    if (obj != null) {
                        int iIntValue2 = ((Number) obj).intValue();
                        return iIntValue2 == 0 ? AbstractC36699Hbm.A02(c36624HaZ, str6, true) : AbstractC44949LDt.A00.A02(c36624HaZ, str6, iIntValue2);
                    }
                }
                C24750yX.A0K(obj, str2);
                throw C0RU.createAndThrow();
            case 17708:
                Object obj7 = c44871L9k.A00.get(0);
                C24750yX.A0K(obj7, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz5 = (HTZ) obj7;
                String strA004 = AbstractC36964HgE.A00(c44871L9k.A02(1));
                C118825ig c118825igA0A = A0A(c36624HaZ, c44871L9k, 2);
                if (htz5.getId() == null) {
                    strA00 = "index_of_child_without_id";
                    str = "bk.action.bloks.IndexOfChild called on a container without an ID";
                    AbstractC36971HgL.A02(strA00, str);
                    return Integer.valueOf(iA00);
                }
                HYP hypA042 = HYL.A04(c118825igA0A);
                if (htz5.getId() != null) {
                    C36941Hfr c36941Hfr = new C36941Hfr(htz5.getId());
                    if (hypA042.A0O) {
                        AbstractC36971HgL.A02("BloksTreeManager", "Trying to access a tree on a destroyed BloksTreeManager");
                    }
                    C2IO.A02(AbstractC36434HSp.A00(16));
                    HTZ htzA01 = AbstractC36967HgH.A01(HYP.A01(hypA042, hypA042.A0I), c36941Hfr, 2);
                    iA00 = htzA01 != null ? AbstractC36910HfK.A00(new C36941Hfr(strA004), htzA01.A0J()) : -1;
                }
                return Integer.valueOf(iA00);
            case 17710:
                List list8 = c44871L9k.A00;
                Object obj8 = list8.get(0);
                C24750yX.A0K(obj8, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
                InterfaceC44543KyP interfaceC44543KyPA01 = LDQ.A01(list8.get(1));
                InterfaceC44543KyP interfaceC44543KyPA012 = LDQ.A01(list8.get(2));
                AbstractC40851qU.A01("Inflate");
                return A1w(c36624HaZ, interfaceC44543KyPA012, interfaceC44543KyPA01, (Map) obj8);
            case 17712:
                Object obj9 = c44871L9k.A00.get(0);
                C24750yX.A0K(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
                Map map3 = (Map) obj9;
                AbstractC40851qU.A01("InflateSync");
                Object objA013 = null;
                try {
                    try {
                        Iterator itA12 = AnonymousClass001.A12(map3);
                        HY0.A00();
                        C42749KJw c42749KJw = new C42749KJw(c36624HaZ, itA12);
                        c42749KJw.BlV();
                        C36529HXg c36529HXg = new C36529HXg(null);
                        AbstractC11850Vz.A06(c36529HXg.A03, new String[]{"InflateSync"});
                        c36529HXg.A01 = "(unknown)";
                        objA013 = AbstractC36535HXo.A01(c36529HXg, c42749KJw);
                    } catch (IOException e) {
                        AbstractC36971HgL.A03("inflate_sync_error", e);
                    }
                    return objA013;
                } finally {
                    AbstractC40851qU.A00();
                }
            case 17744:
                Object obj10 = c44871L9k.A00.get(0);
                C24750yX.A0K(obj10, "null cannot be cast to non-null type kotlin.String");
                String str7 = (String) obj10;
                AbstractC40851qU.A01("ParseEmbedded");
                try {
                    HY0.A00();
                    C36532HXk c36532HXkA00 = C36532HXk.A00(AbstractC36439HSu.A0g(str7));
                    if (c36532HXkA00 == null || (jp0 = c36532HXkA00.A00) == null) {
                        throw AnonymousClass001.A0L("Encountered empty BloksResponse. Could not parse embedded payload");
                    }
                    C40830JUh c40830JUh = jp0.A00;
                    if (c40830JUh != null) {
                        return A0B(c36624HaZ, c40830JUh, null, false, false);
                    }
                    throw AnonymousClass001.A0O();
                } catch (IOException unused) {
                    throw AnonymousClass001.A0L("Could not parse embedded payload");
                }
            default:
                return A1t(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:382:0x01e5 A[PHI: r4
      0x01e5: PHI (r4v14 X.HTZ) = (r4v13 X.HTZ), (r4v21 X.HTZ) binds: [B:360:0x0172, B:368:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x07b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1t(final C36624HaZ c36624HaZ, final C44871L9k c44871L9k, int i) throws PackageManager.NameNotFoundException, NumberFormatException {
        boolean zIsPlaying;
        Context context;
        Context context2;
        C36738HcQ c36738HcQ;
        String str;
        View viewA0B;
        InputMethodManager inputMethodManager;
        boolean z;
        boolean z2;
        Object obj;
        LEF lefValueOf;
        C36738HcQ c36738HcQ2;
        String strA0G;
        switch (i) {
            case 17667:
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                View viewA05 = ((HTZ) objA02).A05(c36624HaZ.A03);
                if (viewA05 == null) {
                    return null;
                }
                viewA05.clearFocus();
                return null;
            case 17669:
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig == null) {
                    throw AnonymousClass001.A0O();
                }
                HTZ htz = (HTZ) AbstractC44810L6p.A0e(c44871L9k, 0);
                C03G c03gA0x = AbstractC22352AkD.A0x();
                C0BN c0bn = new C0BN();
                if (htz != null) {
                    c03gA0x.element = htz.A0E();
                    c0bn.element = htz.getBoolean(36, false);
                }
                A2Y(new K3P(Boolean.valueOf(c0bn.element), (String) c03gA0x.element, new C44048Kpk(1, c0bn, c03gA0x), true), c118825ig);
                return null;
            case 17675:
                C118825ig c118825igA02 = AbstractC44953LDy.A02(c36624HaZ);
                K3P k3p = new K3P(null, null, new C44048Kpk(2, c36624HaZ, LDQ.A01(c44871L9k.A00.get(0))), false);
                C36687Hba c36687Hba = C36687Hba.A03;
                Context context3 = c118825igA02.A00;
                C24750yX.A0C(context3);
                c36687Hba.A05(context3, new C41737Jmi(false, true), k3p, c118825igA02, null);
                return null;
            case 17676:
                C118825ig c118825igA0A = A0A(c36624HaZ, c44871L9k, 0);
                HTZ htz2 = HYL.A04(c118825igA0A).A06;
                str = "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel";
                obj = htz2;
                if (htz2 != null) {
                    View viewA052 = htz2.A05(c118825igA0A);
                    if (viewA052 != null) {
                        InputMethodManager inputMethodManager2 = (InputMethodManager) viewA052.getContext().getSystemService("input_method");
                        if (inputMethodManager2 != null) {
                            inputMethodManager2.hideSoftInputFromWindow(viewA052.getWindowToken(), 0);
                        }
                        viewA052.clearFocus();
                        return null;
                    }
                    Context context4 = c118825igA0A.A00;
                    C24750yX.A0C(context4);
                    Activity activityA00 = C48682NHh.A00(context4, C48682NHh.A00);
                    if (activityA00 == null || (viewA0B = ECF.A0B(activityA00)) == null || (inputMethodManager = (InputMethodManager) context4.getSystemService("input_method")) == null) {
                        return null;
                    }
                    inputMethodManager.hideSoftInputFromWindow(viewA0B.getWindowToken(), 0);
                    return null;
                }
                C24750yX.A0K(obj, str);
                throw C0RU.createAndThrow();
            case 17677:
                Object objA022 = c44871L9k.A02(0);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) objA022;
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                Map map = (Map) objA01;
                Object objA023 = c44871L9k.A02(2);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Number");
                long jLongValue = ((Number) objA023).longValue();
                HTZ htz3 = (HTZ) c44871L9k.A00.get(3);
                if (htz3 == null || (strA0G = htz3.A0G()) == null) {
                    lefValueOf = null;
                } else {
                    String upperCase = strA0G.toUpperCase(Locale.ROOT);
                    C24750yX.A0C(upperCase);
                    lefValueOf = LEF.valueOf(upperCase);
                }
                C24750yX.A0K(lefValueOf, "null cannot be cast to non-null type com.instagram.common.bloks.componentquery.BloksComponentQueryStore.BloksAsyncComponentQueryPurpose");
                boolean z3 = htz3.getBoolean(41, false);
                boolean z4 = htz3.getBoolean(40, false);
                List listAwH = htz3.AwH(43);
                C24750yX.A0C(listAwH);
                Set setA0x = AbstractC12100Xa.A0x(listAwH);
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 == null || (c36738HcQ2 = (C36738HcQ) c118825ig2.A00(R.id._name_removed__res_0x7f0b0237)) == null) {
                    return null;
                }
                c36738HcQ2.A03(lefValueOf, null, str2, map, setA0x, jLongValue, z4, z3);
                return null;
            case 17679:
                Object objA024 = c44871L9k.A02(0);
                return A0E(A0A(c36624HaZ, c44871L9k, 1), objA024 instanceof Number ? AbstractC36964HgE.A00(objA024) : (String) objA024);
            case 17680:
                return A0E(A0A(c36624HaZ, c44871L9k, 1), AbstractC36964HgE.A00(c44871L9k.A02(0)));
            case 17689:
                String string = Settings.Secure.getString(AbstractC44953LDy.A01(c36624HaZ).A00.getContentResolver(), "android_id");
                if (TextUtils.isEmpty(string)) {
                    string = "";
                } else {
                    String[] strArr = AbstractC47546MkC.A00;
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (strArr[i2].equalsIgnoreCase(string)) {
                            string = "";
                        }
                    }
                }
                return AbstractC10760Rg.A0Z("android-", string);
            case 17692:
                Object obj2 = c44871L9k.A00.get(0);
                if (obj2 != null) {
                    return AbstractC36699Hbm.A00(c36624HaZ).A04.get(obj2);
                }
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
                throw C0RU.createAndThrow();
            case 17693:
                String str3 = (String) c44871L9k.A02(0);
                Map map2 = (Map) c44871L9k.A00.get(1);
                C40830JUh c40830JUh = A0H(c36624HaZ, str3).A00.A00.A00;
                if (c40830JUh == null) {
                    throw AnonymousClass001.A0O();
                }
                List list = c36624HaZ.A0D;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    arrayList.addAll(list);
                }
                arrayList.add(Integer.valueOf(HYY.A00.incrementAndGet()));
                return A0B(AbstractC36765Hcv.A01(c36624HaZ, arrayList), c40830JUh, map2, true, true);
            case 17702:
                return A1O(c36624HaZ, c44871L9k);
            case 17716:
                Object obj3 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.component.base.BloksModel>");
                AbstractC36910HfK.A03(HYL.A04(A0A(c36624HaZ, c44871L9k, 3)), AbstractC36964HgE.A00(c44871L9k.A02(2)), (List) obj3);
                return null;
            case 17717:
                Object obj4 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.component.base.BloksModel>");
                AbstractC36910HfK.A04(HYL.A04(A0A(c36624HaZ, c44871L9k, 3)), AbstractC36964HgE.A00(c44871L9k.A02(2)), (List) obj4);
                return null;
            case 17718:
                Object obj5 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.BloksParseResult>");
                String strA00 = AbstractC36964HgE.A00(c44871L9k.A02(2));
                HYP hypA04 = HYL.A04(A0A(c36624HaZ, c44871L9k, 3));
                AbstractC36910HfK.A03(hypA04, strA00, A2T(hypA04, (List) obj5));
                return null;
            case 17719:
                Object obj6 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.BloksParseResult>");
                String strA002 = AbstractC36964HgE.A00(c44871L9k.A02(2));
                HYP hypA042 = HYL.A04(A0A(c36624HaZ, c44871L9k, 3));
                AbstractC36910HfK.A04(hypA042, strA002, A2T(hypA042, (List) obj6));
                return null;
            case 17720:
                Object objA025 = c44871L9k.A02(0);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) objA025;
                Object objA026 = c44871L9k.A02(1);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                Map map3 = (Map) objA026;
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 == null || (c36738HcQ = (C36738HcQ) c118825ig3.A00(R.id._name_removed__res_0x7f0b0237)) == null) {
                    return null;
                }
                c36738HcQ.A04(C0RG.A0C, str4, map3);
                return null;
            case 17722:
                Context context5 = HY0.A00().A00;
                C24750yX.A0C(context5);
                zIsPlaying = true;
                Object objA027 = c44871L9k.A02(1);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                List list2 = (List) objA027;
                Object objA028 = c44871L9k.A02(0);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.String");
                String strA0Z = (String) objA028;
                if (!AbstractC18130li.A0V(strA0Z, "://", false)) {
                    strA0Z = AbstractC10760Rg.A0Z(strA0Z, "://");
                }
                PackageManager packageManager = context5.getPackageManager();
                if (packageManager == null || new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(strA0Z)).resolveActivity(packageManager) == null) {
                    zIsPlaying = false;
                } else if (!list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (packageManager.getPackageInfo(AnonymousClass001.A0h(it), 0) != null) {
                        }
                    }
                    zIsPlaying = false;
                }
                return Boolean.valueOf(zIsPlaying);
            case 17725:
                Object objA00 = c44871L9k.A00();
                str = "null cannot be cast to non-null type kotlin.Number";
                obj = objA00;
                if (objA00 != null) {
                    int iIntValue = ((Number) objA00).intValue();
                    Object objA012 = c44871L9k.A01();
                    if (objA012 == null) {
                        C24750yX.A0K(objA012, "null cannot be cast to non-null type kotlin.String");
                        throw C0RU.createAndThrow();
                    }
                    String str5 = (String) objA012;
                    String str6 = (String) c44871L9k.A02(2);
                    Map map4 = (Map) c44871L9k.A00.get(3);
                    Map map5 = (Map) (map4 != null ? map4.get("points") : null);
                    if (map5 != null) {
                        for (Map.Entry entry : map5.entrySet()) {
                            LDH.A03((Long) entry.getValue(), str5, AbstractC10760Rg.A0b(str6, (String) entry.getKey(), '_'), C05A.A0E(), iIntValue);
                        }
                    }
                    Map map6 = (Map) (map4 != null ? map4.get("annotations") : null);
                    if (map6 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map6.size()));
                        for (Map.Entry entry2 : map6.entrySet()) {
                            linkedHashMap.put(AbstractC10760Rg.A0b(str6, (String) entry2.getKey(), '_'), entry2.getValue());
                        }
                        C4D5 c4d5A00 = LDH.A00(str5, iIntValue);
                        if (c4d5A00 != null) {
                            LDH.A02(c4d5A00, linkedHashMap);
                            return null;
                        }
                    }
                    return null;
                }
                C24750yX.A0K(obj, str);
                throw C0RU.createAndThrow();
            case 17728:
                HTZ htz4 = (HTZ) c44871L9k.A00.get(0);
                if (htz4 == null) {
                    return null;
                }
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 != null) {
                    return A0D(c118825ig4, c36624HaZ, htz4);
                }
                throw AnonymousClass001.A0O();
            case 17729:
                Context context6 = AbstractC44953LDy.A01(c36624HaZ).A00;
                C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                List list3 = c44871L9k.A00;
                Object obj7 = list3.get(2);
                C24750yX.A0C(obj7);
                String str7 = (String) obj7;
                String str8 = (String) list3.get(4);
                if (!c111455Kn.A09()) {
                    return null;
                }
                C24750yX.A0G(str7, 1);
                C111455Kn.A04(context6, c111455Kn, str7, str8, null, null);
                return null;
            case 17730:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                HTZ htz5 = (HTZ) c44871L9k.A00.get(0);
                if (htz5 == null) {
                    return null;
                }
                HTZ htzA08 = htz5.A08();
                if (htzA08 == null) {
                    throw C18N.A0j();
                }
                C36687Hba.A03.A04(abstractC36523HXaA01.A00, new C41737Jmi(false, true), new C48966NeD(1, abstractC36523HXaA01, c36624HaZ, HYD.A00(c36624HaZ, htzA08), htz5), c36624HaZ.A03);
                return null;
            case 17732:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                HYD hyd = (HYD) c44871L9k.A00.get(0);
                if (hyd == null) {
                    return null;
                }
                Pair pairA04 = A04(hyd);
                HTZ htzA082 = ((HTZ) pairA04.first).A08();
                if (htzA082 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                K3Q k3q = new K3Q(pairA04, abstractC36523HXaA012, c36624HaZ, htzA082, A2U(c36624HaZ, (HTZ) pairA04.first, 65), 0);
                C36687Hba c36687Hba2 = C36687Hba.A03;
                Context context7 = abstractC36523HXaA012.A00;
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c36687Hba2.A04(context7, new C41737Jmi(false, true), k3q, c118825ig5);
                return null;
            case 17734:
                AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                Context context8 = abstractC36523HXaA013.A00;
                C273418w c273418wA00 = C273318u.A00(131714);
                HTZ htz6 = (HTZ) c44871L9k.A02(0);
                Map map7 = (Map) c44871L9k.A02(1);
                List list4 = c44871L9k.A00;
                Object obj8 = list4.get(2);
                C24750yX.A0C(obj8);
                HTZ htz7 = (HTZ) obj8;
                List list5 = (List) list4.get(3);
                HTZ htz8 = null;
                if (list5 != null) {
                    Iterator it2 = list5.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            HTZ htz9 = (HTZ) next;
                            C24750yX.A0G(htz9, 0);
                            if (htz9.A05 == 15821) {
                                htz8 = next;
                            }
                        }
                    }
                    htz8 = htz8;
                    if (htz8 != null) {
                        z = htz8.getBoolean(36, true);
                        z2 = htz8.getBoolean(40, false);
                    } else {
                        z = true;
                        z2 = false;
                    }
                }
                InterfaceC44543KyP interfaceC44543KyPA0C = htz8 != null ? htz8.A0C() : null;
                HashMap mapA02 = LDT.A02(map7);
                String string2 = htz6.getString(35);
                if (string2 == null) {
                    throw AnonymousClass001.A0O();
                }
                HashMap mapA10 = C18N.A10();
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Map mapA2U = A2U(c36624HaZ, htz7, 35);
                if (mapA02 != null) {
                    mapA10 = mapA02;
                }
                C24750yX.A0F(mapA2U);
                Iterator itA12 = AnonymousClass001.A12(mapA2U);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    C24750yX.A0C(key);
                    Object value = entryA13.getValue();
                    C24750yX.A0C(value);
                    linkedHashMapA10.put(key, value);
                }
                Ne9 ne9 = new Ne9(abstractC36523HXaA013, new C34596Gc7(0, c36624HaZ, abstractC36523HXaA013, interfaceC44543KyPA0C), new C46106LqV(null, null, string2, null, mapA10, linkedHashMapA10, 719983200, false), c273418wA00, z2, z);
                C36687Hba c36687Hba3 = C36687Hba.A03;
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 == null) {
                    throw AnonymousClass001.A0O();
                }
                c36687Hba3.A04(context8, new C41737Jmi(false, true), ne9, c118825ig6);
                return null;
            case 17739:
                final C118825ig c118825ig7 = c36624HaZ.A03;
                c118825ig7.getClass();
                List list6 = c44871L9k.A00;
                Object obj9 = list6.get(0);
                C06D.A02(obj9);
                final HTZ htz10 = (HTZ) obj9;
                final HTZ htz11 = (HTZ) list6.get(2);
                final Map mapA2U2 = A2U(c36624HaZ, htz11, 38);
                InterfaceC44628Kzm interfaceC44628Kzm = new InterfaceC44628Kzm() { // from class: X.NeA
                    @Override // p000X.InterfaceC44628Kzm
                    public final void ASV(Context context9, C118825ig c118825ig8, Integer num) {
                        int i3;
                        C118825ig c118825ig9 = c118825ig7;
                        HTZ htz12 = htz10;
                        C44871L9k c44871L9k2 = c44871L9k;
                        Map map8 = mapA2U2;
                        C36624HaZ c36624HaZ2 = c36624HaZ;
                        HTZ htz13 = htz11;
                        AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) (c118825ig8 != null ? c118825ig8.A02 : c118825ig9.A02);
                        if (abstractC36523HXa instanceof LD7) {
                            LD7 ld7 = (LD7) abstractC36523HXa;
                            String strA04 = LFN.A04(htz12);
                            C48198Mvn c48198Mvn = new C48198Mvn();
                            c48198Mvn.A06 = htz12;
                            if (htz12.A05 == 13647) {
                                i3 = 43;
                            } else {
                                if (!LFN.A07(htz12)) {
                                    throw AnonymousClass001.A0L("screen should be an instance of BloksScreenData or BloksScreenV2Data");
                                }
                                i3 = 38;
                            }
                            HTZ htzB0l = htz12.B0l(i3);
                            if (htzB0l != null) {
                                c48198Mvn.A04 = HYD.A00(c36624HaZ2, htzB0l);
                            }
                            C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
                            HashMap mapA022 = LDT.A02((HashMap) AbstractC44810L6p.A0e(c44871L9k2, 1));
                            if (mapA022 == null) {
                                mapA022 = AnonymousClass001.A0w();
                            }
                            Bundle bundleA0G = C18N.A0G();
                            N4M.A01(bundleA0G, c49946O5f);
                            LGO lgo = new LGO(null, null, null, htz12, null, strA04, LFN.A02(htz12), null, mapA022, AnonymousClass001.A0t(), LFN.A06(c36624HaZ2, htz12), map8, map8, -1, LFN.A00(htz12), -1L, -1L, false, false);
                            AbstractC48679NHa.A00(context9, strA04, lgo.A0A, mapA022);
                            LGO.A04(bundleA0G, lgo);
                            Integer num2 = C0RG.A0Y;
                            if (htz13 != null) {
                                if (htz13.getBoolean(36, false)) {
                                    num2 = C0RG.A0u;
                                } else if ("modal".equals(AbstractC22357AkI.A11(htz13, TraceEventType.Push, 35))) {
                                    num2 = C0RG.A0j;
                                }
                            }
                            LDW ldwA00 = AbstractC47010Mad.A00(bundleA0G, 100, false);
                            String strA05 = LFN.A05(htz12);
                            InterfaceC875145m interfaceC875145mA02 = ld7.A02();
                            if (interfaceC875145mA02 != null) {
                                interfaceC875145mA02.DA6(ldwA00, num2, strA05);
                                return;
                            }
                        }
                        String strA042 = LFN.A04(htz12);
                        C48198Mvn c48198Mvn2 = new C48198Mvn();
                        c48198Mvn2.A06 = htz12;
                        C49946O5f c49946O5f2 = new C49946O5f(c48198Mvn2);
                        Map mapA06 = LFN.A06(c36624HaZ2, htz12);
                        HashMap mapA023 = LDT.A02((HashMap) AbstractC44810L6p.A0e(c44871L9k2, 1));
                        if (mapA023 == null) {
                            mapA023 = AnonymousClass001.A0w();
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.putAll(mapA06);
                        L7Y.A01(context9, c49946O5f2, htz12, strA042, LFN.A02(htz12), arrayListA0t, mapA0w, map8, mapA023, 719983200);
                    }
                };
                C36687Hba c36687Hba4 = C36687Hba.A03;
                Context context9 = c118825ig7.A00;
                C24750yX.A0G(context9, 1);
                c36687Hba4.A05(context9, new C41737Jmi(false, true), interfaceC44628Kzm, c118825ig7, null);
                return null;
            case 17741:
                C118825ig c118825ig8 = c36624HaZ.A03;
                c118825ig8.getClass();
                LD7 ld7 = (LD7) c118825ig8.A02;
                List list7 = c44871L9k.A00;
                Object obj10 = list7.get(0);
                C06D.A02(obj10);
                String str9 = (String) obj10;
                HashMap mapA022 = LDT.A02((HashMap) list7.get(1));
                if (mapA022 == null) {
                    mapA022 = AnonymousClass001.A0w();
                }
                return A0e(ld7, mapA022, str9);
            case 17748:
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.String");
                C40830JUh c40830JUh2 = A0H(c36624HaZ, (String) objA029).A00.A00.A00;
                if (c40830JUh2 != null) {
                    return A0B(c36624HaZ, c40830JUh2, null, true, false);
                }
                throw AnonymousClass001.A0O();
            case 17749:
                C118825ig c118825igA022 = AbstractC44953LDy.A02(c36624HaZ);
                K3P k3p2 = new K3P(null, null, OQW.A00, true);
                C36687Hba c36687Hba5 = C36687Hba.A03;
                Context context10 = c118825igA022.A00;
                C24750yX.A0C(context10);
                c36687Hba5.A05(context10, new C41737Jmi(false, true), k3p2, c118825igA022, null);
                return null;
            case 17750:
                String strA003 = AbstractC36964HgE.A00(c44871L9k.A02(0));
                Object obj11 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj11, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.component.base.BloksModel>");
                HYL.A04(A0A(c36624HaZ, c44871L9k, 2)).A0E(new C36941Hfr(strA003), new C39377Iny(obj11, 0));
                return null;
            case 17751:
                String strA004 = AbstractC36964HgE.A00(c44871L9k.A02(0));
                Object obj12 = c44871L9k.A00.get(1);
                C24750yX.A0K(obj12, "null cannot be cast to non-null type kotlin.collections.List<com.instagram.common.bloks.BloksParseResult>");
                HYP hypA043 = HYL.A04(A0A(c36624HaZ, c44871L9k, 2));
                hypA043.A0E(new C36941Hfr(strA004), new C39377Iny(A2T(hypA043, (List) obj12), 0));
                return null;
            case 17924:
            case 17959:
                C118825ig c118825ig9 = c36624HaZ.A03;
                if (c118825ig9 != null && (context = c118825ig9.A00) != null) {
                    C50d c50dA00 = C50c.A00(context);
                    C24750yX.A0C(c50dA00);
                    zIsPlaying = c50dA00.A01;
                }
                return Boolean.valueOf(zIsPlaying);
            case 17925:
                C118825ig c118825ig10 = c36624HaZ.A03;
                if (c118825ig10 != null && (context2 = c118825ig10.A00) != null) {
                    C50d c50dA002 = C50c.A00(context2);
                    C24750yX.A0C(c50dA002);
                    zIsPlaying = c50dA002.A02;
                }
                return Boolean.valueOf(zIsPlaying);
            case 19542:
                HTZ htz12 = (HTZ) c44871L9k.A02(0);
                C118825ig c118825ig11 = c36624HaZ.A03;
                if (c118825ig11 == null) {
                    throw AnonymousClass001.A0O();
                }
                C36979HgT c36979HgT = (C36979HgT) AbstractC22353AkE.A0s(htz12, c118825ig11);
                InterfaceC76573fZ interfaceC76573fZ = c36979HgT.A00;
                zIsPlaying = interfaceC76573fZ != null ? interfaceC76573fZ.isPlaying() : c36979HgT.A01.A04;
                return Boolean.valueOf(zIsPlaying);
            case 20285:
                Object objA0210 = c44871L9k.A02(0);
                C24750yX.A0K(objA0210, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                View viewA053 = ((HTZ) objA0210).A05(c36624HaZ.A03);
                if (viewA053 instanceof RCTextView) {
                    RCTextView rCTextView = (RCTextView) viewA053;
                    if (!rCTextView.A0G) {
                        Layout layout = rCTextView.A0B;
                        SparseIntArray sparseIntArray = AbstractC36661HbA.A00;
                        int i3 = 0;
                        while (true) {
                            if (i3 < layout.getLineCount()) {
                                if (layout.getEllipsisCount(i3) > 0) {
                                    if (i3 != -1) {
                                    }
                                    return Boolean.valueOf(zIsPlaying);
                                }
                                i3++;
                            }
                        }
                    }
                    zIsPlaying = true;
                    return Boolean.valueOf(zIsPlaying);
                }
                AbstractC36971HgL.A02(AbstractC56223RyW.A00(111), "called on non-text component");
                zIsPlaying = false;
                return Boolean.valueOf(zIsPlaying);
            case 20362:
                C131276Fw c131276Fw = (C131276Fw) C272118f.A01(66885);
                Object objA0211 = c44871L9k.A02(1);
                C24750yX.A0K(objA0211, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                C167227rv c167227rvA09 = A09(c131276Fw, c36624HaZ.A03, (HTZ) objA0211);
                C24750yX.A0G(c167227rvA09, 0);
                C167327sI c167327sIA04 = c167227rvA09.A04();
                if (c167327sIA04 != null && c167327sIA04.BZT()) {
                    zIsPlaying = true;
                }
                return Boolean.valueOf(zIsPlaying);
            case 22373:
                zIsPlaying = false;
                if (c44871L9k.A00.get(0) == null) {
                }
                return Boolean.valueOf(zIsPlaying);
            case 22824:
                Object systemService = HY0.A00().A00.getSystemService("accessibility");
                AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
                zIsPlaying = false;
                if (accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                }
                return Boolean.valueOf(zIsPlaying);
            default:
                return A1n(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:261:0x016e, code lost:
    
        if (r1 != null) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x017d, code lost:
    
        if (r1 != null) goto L267;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0334  */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.animation.Animator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1u(C36624HaZ c36624HaZ, C44871L9k c44871L9k, int i) {
        Context context;
        Context context2;
        Context context3;
        Object objValueOf;
        Animator animatorA02;
        boolean z;
        Animator animatorA022;
        Animator animatorA023;
        Animator animatorA024;
        Object[] objArrCopyOf;
        String str;
        Animator animatorA025;
        C36951Hg1 c36951Hg1 = null;
        switch (i) {
            case 17511:
                ((FbSharedPreferences) ((C34169GAk) C272118f.A01(98648)).A02.A00.get()).edit().putBoolean(AbstractC33631Fsq.A00, AbstractC36841HeB.A01(c44871L9k.A02(0))).commit();
                return null;
            case 17514:
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) objA02;
                InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP);
                C273418w c273418wA00 = C273318u.A00(115547);
                C272118f.A01(132555);
                C24750yX.A0G(str2, 0);
                return Integer.valueOf(AbstractC58504TJx.A00(str2).A01(new C49665Nsz(c273418wA00, c36624HaZ, interfaceC44543KyP)));
            case 17515:
                C273418w c273418wA002 = C273318u.A00(115547);
                C272118f.A01(132555);
                Object objA022 = c44871L9k.A02(0);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) objA022;
                InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP2);
                C24750yX.A0G(str3, 0);
                return Integer.valueOf(AbstractC58504TJx.A00(str3).A01(new Nt0(c273418wA002, c36624HaZ, interfaceC44543KyP2)));
            case 17517:
                C272118f.A01(132555);
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) objA023;
                Object objA024 = c44871L9k.A02(1);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Number) objA024).intValue();
                C24750yX.A0G(str4, 0);
                return Boolean.valueOf(AbstractC58504TJx.A00(str4).A03(iIntValue));
            case 17518:
                C272118f.A01(132555);
                Object objA025 = c44871L9k.A02(0);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.String");
                String str5 = (String) objA025;
                Object objA026 = c44871L9k.A02(1);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.Int");
                C24750yX.A0G(str5, 0);
                HashMap map = AbstractC58504TJx.A00(str5).A05;
                synchronized (map) {
                    map.remove(objA026);
                }
                return null;
            case 17519:
                C118825ig c118825ig = c36624HaZ.A03;
                if (c118825ig != null) {
                    Object objA00 = c44871L9k.A00();
                    C24750yX.A0K(objA00, "null cannot be cast to non-null type android.animation.Animator");
                    Animator animator = (Animator) objA00;
                    C36952Hg2.A05(animator, c118825ig, c36624HaZ, A0J(c44871L9k));
                    return animator;
                }
                return c36951Hg1;
            case 17520:
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 != null) {
                    Object objA002 = c44871L9k.A00();
                    C24750yX.A0K(objA002, "null cannot be cast to non-null type android.animation.Animator");
                    Animator animator2 = (Animator) objA002;
                    Object objA01 = c44871L9k.A01();
                    AbstractC44810L6p.A1J(objA01);
                    C36952Hg2.A06(animator2, c118825ig2, (String) objA01);
                    return animator2;
                }
                return c36951Hg1;
            case 17522:
                Object objA027 = c44871L9k.A02(0);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type android.animation.Animator");
                animatorA025 = (Animator) objA027;
                animatorA025.cancel();
                return null;
            case 17523:
                C118825ig c118825ig3 = c36624HaZ.A03;
                if (c118825ig3 != null) {
                    animatorA025 = C36952Hg2.A02(c118825ig3, A2N(c44871L9k));
                    break;
                }
                return c36951Hg1;
            case 17525:
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 != null) {
                    animatorA025 = C36952Hg2.A02(c118825ig4, A2N(c44871L9k));
                    break;
                }
                return c36951Hg1;
            case 17526:
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 != null) {
                    InterfaceC44543KyP interfaceC44543KyP3 = ((LDQ) c44871L9k.A02(0)).A00;
                    C24750yX.A0C(interfaceC44543KyP3);
                    List list = c44871L9k.A00;
                    InterfaceC44543KyP interfaceC44543KyPA01 = LDQ.A01(list.get(1));
                    float fFloatValue = ((Number) c44871L9k.A02(2)).floatValue();
                    float fFloatValue2 = ((Number) c44871L9k.A02(3)).floatValue();
                    float fFloatValue3 = ((Number) c44871L9k.A02(4)).floatValue();
                    TimeInterpolator timeInterpolator = (TimeInterpolator) list.get(5);
                    c36951Hg1 = new C36951Hg1();
                    c36951Hg1.setFloatValues(fFloatValue, fFloatValue2);
                    c36951Hg1.setDuration((long) (fFloatValue3 * C36952Hg2.A00));
                    c36951Hg1.setInterpolator(timeInterpolator);
                    c36951Hg1.addUpdateListener(new LF5(interfaceC44543KyP3, c36624HaZ, 0));
                    if (interfaceC44543KyPA01 != null) {
                        C36952Hg2.A05(c36951Hg1, c118825ig5, c36624HaZ, interfaceC44543KyPA01);
                    }
                }
                return c36951Hg1;
            case 17527:
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 != null) {
                    return A0z(c118825ig6, c36624HaZ, c44871L9k);
                }
                return c36951Hg1;
            case 17528:
                return A06(c36624HaZ, c44871L9k);
            case 17531:
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 != null) {
                    Object objA003 = c44871L9k.A00();
                    AbstractC44810L6p.A1J(objA003);
                    ((AbstractMap) c118825ig7.A00(R.id._name_removed__res_0x7f0b0234)).remove(objA003);
                    return null;
                }
                return c36951Hg1;
            case 17532:
                Object objA028 = c44871L9k.A02(0);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type android.animation.ValueAnimator");
                Object animatedValue = ((ValueAnimator) objA028).getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                String str6 = String.format(Locale.US, "#%08x", Arrays.copyOf(new Object[]{animatedValue}, 1));
                C24750yX.A0C(str6);
                return str6;
            case 17533:
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type com.bloks.stdlib.animation.BloksDimensionValueAnimator");
                LN6 ln6 = (LN6) objA029;
                Object animatedValue2 = ln6.getAnimatedValue();
                C24750yX.A0K(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                Number number = (Number) animatedValue2;
                float fFloatValue4 = number.floatValue();
                Integer num = ln6.A00;
                Integer num2 = C0RG.A00;
                Locale locale = Locale.US;
                Object[] objArr = new Object[1];
                if (num == num2) {
                    objArr[0] = number;
                    objArrCopyOf = Arrays.copyOf(objArr, 1);
                    str = "%.2f%%";
                } else {
                    objArr[0] = Integer.valueOf(C09670Ly.A01(fFloatValue4));
                    objArrCopyOf = Arrays.copyOf(objArr, 1);
                    str = "%dpx";
                }
                return C18N.A0x(locale, str, objArrCopyOf);
            case 17534:
                C118825ig c118825ig8 = c36624HaZ.A03;
                objValueOf = Float.valueOf(0.0f);
                if (c118825ig8 != null && (animatorA024 = C36952Hg2.A02(c118825ig8, A2N(c44871L9k))) != null) {
                    return Float.valueOf(C36952Hg2.A00(animatorA024) / C36952Hg2.A00);
                }
                return objValueOf;
            case 17535:
                Object animatedValue3 = ((ValueAnimator) c44871L9k.A02(0)).getAnimatedValue();
                if (animatedValue3 != null) {
                    return AbstractC36841HeB.A00(((Number) animatedValue3).floatValue());
                }
                C24750yX.A0K(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                throw C0RU.createAndThrow();
            case 17536:
                C118825ig c118825ig9 = c36624HaZ.A03;
                if (c118825ig9 != null && (animatorA023 = C36952Hg2.A02(c118825ig9, A2N(c44871L9k))) != null) {
                    long jA01 = C36952Hg2.A01(animatorA023);
                    if (jA01 == -1) {
                        return -1L;
                    }
                    return Float.valueOf(jA01 / C36952Hg2.A00);
                }
                return c36951Hg1;
            case 17537:
                C118825ig c118825ig10 = c36624HaZ.A03;
                z = false;
                if (c118825ig10 == null) {
                    return false;
                }
                if (C36952Hg2.A02(c118825ig10, A2P(c44871L9k, 0)) != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 17539:
                return A07(c36624HaZ, c44871L9k);
            case 17540:
                C118825ig c118825ig11 = c36624HaZ.A03;
                if (c118825ig11 != null) {
                    InterfaceC44543KyP interfaceC44543KyPA012 = LDQ.A01(c44871L9k.A00.get(0));
                    float fFloatValue5 = ((Number) c44871L9k.A02(1)).floatValue();
                    List<Animator> list2 = (List) c44871L9k.A02(2);
                    long j = (long) (fFloatValue5 * C36952Hg2.A00);
                    C24750yX.A0G(list2, 1);
                    A2a(c118825ig11, list2);
                    if (list2.size() == 1) {
                        Animator animator3 = (Animator) AbstractC12100Xa.A0U(list2);
                        C36952Hg2.A03(animator3, j);
                        objValueOf = animator3;
                    } else {
                        for (Animator animator4 : list2) {
                            HYL.A08(animator4, c118825ig11);
                            C36952Hg2.A03(animator4, j);
                        }
                        objValueOf = new C36956Hg6(C0RG.A00, list2);
                    }
                    if (interfaceC44543KyPA012 != null) {
                        C36952Hg2.A05(objValueOf, c118825ig11, c36624HaZ, interfaceC44543KyPA012);
                        return objValueOf;
                    }
                    return objValueOf;
                }
                return c36951Hg1;
            case 17541:
                C118825ig c118825ig12 = c36624HaZ.A03;
                objValueOf = false;
                if (c118825ig12 != null && (animatorA022 = C36952Hg2.A02(c118825ig12, A2P(c44871L9k, 0))) != null) {
                    boolean zIsPaused = animatorA022.isPaused();
                    animatorA022.pause();
                    if (!zIsPaused) {
                        boolean zIsPaused2 = animatorA022.isPaused();
                        z = true;
                        if (!zIsPaused2) {
                            z = false;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                return objValueOf;
            case 17543:
                C118825ig c118825ig13 = c36624HaZ.A03;
                objValueOf = false;
                if (c118825ig13 != null && (animatorA02 = C36952Hg2.A02(c118825ig13, A2P(c44871L9k, 0))) != null) {
                    boolean zIsPaused3 = animatorA02.isPaused();
                    animatorA02.resume();
                    if (zIsPaused3) {
                        boolean zIsPaused4 = animatorA02.isPaused();
                        z = true;
                        if (zIsPaused4) {
                        }
                    }
                    return Boolean.valueOf(z);
                }
                return objValueOf;
            case 17544:
                C118825ig c118825ig14 = c36624HaZ.A03;
                if (c118825ig14 != null) {
                    Object objA004 = c44871L9k.A00();
                    C24750yX.A0K(objA004, "null cannot be cast to non-null type kotlin.collections.List<android.animation.Animator>");
                    List list3 = (List) objA004;
                    C24750yX.A0G(list3, 1);
                    A2a(c118825ig14, list3);
                    int size = list3.size();
                    if (size == 1) {
                        return AbstractC12100Xa.A0U(list3);
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        Animator animator5 = (Animator) list3.get(i2);
                        HYL.A08(animator5, c118825ig14);
                        if (i2 > 0) {
                            Animator animator6 = (Animator) list3.get(i2 - 1);
                            C36952Hg2.A03(animator5, animator6.getStartDelay() + animator6.getDuration());
                        }
                    }
                    return new C36956Hg6(C0RG.A01, list3);
                }
                return c36951Hg1;
            case 17545:
                C118825ig c118825ig15 = c36624HaZ.A03;
                if (c118825ig15 != null) {
                    String strA2N = A2N(c44871L9k);
                    Object objA012 = c44871L9k.A01();
                    C24750yX.A0K(objA012, "null cannot be cast to non-null type kotlin.Number");
                    float fA00 = C18N.A00(objA012);
                    Animator animatorA026 = C36952Hg2.A02(c118825ig15, strA2N);
                    if (animatorA026 != null) {
                        C36952Hg2.A04(animatorA026, (long) (fA00 * C36952Hg2.A00));
                        return null;
                    }
                }
                return c36951Hg1;
            case 17546:
                C118825ig c118825ig16 = c36624HaZ.A03;
                if (c118825ig16 != null) {
                    return A1D(c118825ig16, c44871L9k);
                }
                return c36951Hg1;
            case 17547:
                C118825ig c118825ig17 = c36624HaZ.A03;
                if (c118825ig17 != null) {
                    Animator animator7 = (Animator) c44871L9k.A02(0);
                    C36952Hg2 c36952Hg2 = C36952Hg2.A01;
                    StringBuilder sb = new StringBuilder();
                    sb.append("NO_ID");
                    sb.append(UUID.randomUUID());
                    String string = sb.toString();
                    C36952Hg2.A06(animator7, c118825ig17, string);
                    InterfaceC44570Kyq interfaceC44570Kyq = c36624HaZ.A02;
                    c36952Hg2.A07(c118825ig17, string, interfaceC44570Kyq != null ? interfaceC44570Kyq.AxA() : null, true);
                    return null;
                }
                return c36951Hg1;
            case 17548:
                C118825ig c118825ig18 = c36624HaZ.A03;
                if (c118825ig18 != null) {
                    String strA2P = A2P(c44871L9k, 0);
                    C36952Hg2 c36952Hg22 = C36952Hg2.A01;
                    InterfaceC44570Kyq interfaceC44570Kyq2 = c36624HaZ.A02;
                    c36952Hg22.A07(c118825ig18, strA2P, interfaceC44570Kyq2 != null ? interfaceC44570Kyq2.AxA() : null, false);
                    return null;
                }
                return c36951Hg1;
            case 19742:
                C118825ig c118825ig19 = c36624HaZ.A03;
                if (c118825ig19 != null && (context3 = c118825ig19.A00) != null) {
                    C122545pm c122545pm = (C122545pm) AbstractC29061Hl.A06(AbstractC93764aE.A08(context3), 82247);
                    AbstractC36680HbT.A00(c36624HaZ, AbstractC44810L6p.A0a(AbstractC22355AkG.A0k((c122545pm.A03() == EnumC122555pn.A05 || c122545pm.A03() == EnumC122555pn.A02) ? "success" : "failure"), c118825ig19, 1), LDQ.A00(c44871L9k, 1));
                    return null;
                }
                return c36951Hg1;
            case 19764:
                C118825ig c118825ig20 = c36624HaZ.A03;
                if (c118825ig20 != null && (context2 = c118825ig20.A00) != null) {
                    Object objA0210 = c44871L9k.A02(0);
                    C24750yX.A0K(objA0210, "null cannot be cast to non-null type kotlin.String");
                    Object objA013 = c44871L9k.A01();
                    C24750yX.A0K(objA013, "null cannot be cast to non-null type kotlin.String");
                    FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context2);
                    Message messageA03 = ((C36611i3) AbstractC29061Hl.A06(fbUserSessionA08, 16671)).A03(ThreadKey.A05(Long.parseLong((String) objA0210)), (String) objA013);
                    if (messageA03 != null) {
                        ((C181048fV) AbstractC272018e.A07(context2, 114934)).A02(context2, fbUserSessionA08, messageA03, false, false);
                        return null;
                    }
                }
                return c36951Hg1;
            case 19868:
                C118825ig c118825ig21 = c36624HaZ.A03;
                if (c118825ig21 != null) {
                    Context context4 = c118825ig21.A00;
                    C24750yX.A0C(context4);
                    InterfaceC44543KyP interfaceC44543KyPA0J = A0J(c44871L9k);
                    InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 2);
                    FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(context4);
                    if (fbFragmentActivityA0K != null) {
                        LWK lwk = new LWK(2, c36624HaZ, interfaceC44543KyPA0J, interfaceC44543KyPA00, c118825ig21);
                        Intent intentA0E = C18N.A0E(fbFragmentActivityA0K, AddCardActivity.class);
                        fbFragmentActivityA0K.A5G(lwk);
                        C18O.A0M().A0A(fbFragmentActivityA0K, intentA0E, 5465);
                        return null;
                    }
                }
                return c36951Hg1;
            case 19878:
                C273418w c273418wA003 = C273318u.A00(132213);
                if (AbstractC44953LDy.A01(c36624HaZ) instanceof LD7) {
                    C118825ig c118825ig22 = c36624HaZ.A03;
                    C24750yX.A0K(c118825ig22, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                    Context context5 = c118825ig22.A00;
                    C24750yX.A0C(context5);
                    InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 3);
                    FbFragmentActivity fbFragmentActivityA0K2 = AbstractC44812L6r.A0K(context5);
                    LWJ lwj = new LWJ(2, interfaceC44543KyPA002, fbFragmentActivityA0K2, c36624HaZ);
                    if (fbFragmentActivityA0K2 != null) {
                        fbFragmentActivityA0K2.A5G(lwj);
                    }
                    AbstractC10200Or.A06(fbFragmentActivityA0K2, ND2.A00(context5, null, (ND2) C273418w.A0D(c273418wA003), null, null, false), 50);
                    return null;
                }
                return c36951Hg1;
            case 19911:
                Context context6 = AbstractC44953LDy.A01(c36624HaZ).A00;
                Intent intent = new Intent(context6, (Class<?>) PaymentsPreferenceActivity.class);
                InterfaceC44543KyP interfaceC44543KyP4 = ((LDQ) c44871L9k.A02(1)).A00;
                C24750yX.A0C(interfaceC44543KyP4);
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) AnonymousClass039.A00(context6, FbFragmentActivity.class);
                if (fbFragmentActivity != null) {
                    AbstractC10200Or.A06(fbFragmentActivity, intent, 10001);
                    fbFragmentActivity.A5G(new LWL(c36624HaZ, interfaceC44543KyP4, 7));
                    return null;
                }
                return c36951Hg1;
            case 19965:
                C118825ig c118825ig23 = c36624HaZ.A03;
                if (c118825ig23 != null && (context = c118825ig23.A00) != null) {
                    C273418w.A0E(ECF.A0a()).execute(new OD2(AbstractC44812L6r.A07(context), C273518x.A00(131563), C273518x.A00(67075)));
                    return null;
                }
                return c36951Hg1;
            default:
                return A1s(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1v(C36624HaZ c36624HaZ, C44871L9k c44871L9k, C118825ig c118825ig, AbstractC36523HXa abstractC36523HXa) {
        Integer num;
        Integer num2;
        MVI mviA0M;
        MVI mviA0M2;
        Button button;
        SparseArray sparseArray;
        int i;
        Button button2;
        SparseArray sparseArray2;
        int i2;
        Button button3;
        SparseArray sparseArray3;
        int i3;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        MVI mviA0M3;
        Context context = abstractC36523HXa.A00;
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66205);
        MigColorScheme migColorScheme2 = (MigColorScheme) C273318u.A05(context, 66204);
        HTZ htzA0G = A0G(c44871L9k, 0);
        C24750yX.A0G(htzA0G, 3);
        boolean z = htzA0G.getBoolean(53, true);
        String strA00 = AbstractC22351AkC.A00(14);
        int iIntValue = -1;
        int iIntValue2 = -1;
        int iIntValue3 = -1;
        int iIntValue4 = -1;
        int i4 = -1;
        int iB7S = migColorScheme.B7S();
        int iB7S2 = migColorScheme2.B7S();
        int iAwF = migColorScheme.AwF();
        int iAwF2 = migColorScheme2.AwF();
        int iAmk = migColorScheme.Amk();
        int iAmk2 = migColorScheme2.Amk();
        int iAwF3 = migColorScheme.AwF();
        int iAwF4 = migColorScheme2.AwF();
        MVI mviA0M4 = A0M(c118825ig, c36624HaZ, htzA0G, 36);
        int iIntValue5 = -1;
        int iIntValue6 = -16777216;
        if ((mviA0M4 != null ? mviA0M4.A04 : null) != null || ((mviA0M3 = A0M(c118825ig, c36624HaZ, htzA0G, 36)) != null && mviA0M3.A03 != null)) {
            MVI mviA0M5 = A0M(c118825ig, c36624HaZ, htzA0G, 36);
            iIntValue = (mviA0M5 == null || (num2 = mviA0M5.A03) == null) ? -16777216 : num2.intValue();
            MVI mviA0M6 = A0M(c118825ig, c36624HaZ, htzA0G, 36);
            if (mviA0M6 != null && (num = mviA0M6.A04) != null) {
                iIntValue2 = num.intValue();
            }
        }
        MVI mviA0M7 = A0M(c118825ig, c36624HaZ, htzA0G, 38);
        if ((mviA0M7 != null && mviA0M7.A04 != null) || ((mviA0M = A0M(c118825ig, c36624HaZ, htzA0G, 38)) != null && mviA0M.A03 != null)) {
            MVI mviA0M8 = A0M(c118825ig, c36624HaZ, htzA0G, 38);
            iIntValue3 = (mviA0M8 == null || (num6 = mviA0M8.A03) == null) ? -16777216 : num6.intValue();
            MVI mviA0M9 = A0M(c118825ig, c36624HaZ, htzA0G, 38);
            if (mviA0M9 != null && (num5 = mviA0M9.A04) != null) {
                iIntValue4 = num5.intValue();
            }
        }
        MVI mviA0M10 = A0M(c118825ig, c36624HaZ, htzA0G, 44);
        if ((mviA0M10 != null && mviA0M10.A04 != null) || ((mviA0M2 = A0M(c118825ig, c36624HaZ, htzA0G, 44)) != null && mviA0M2.A03 != null)) {
            MVI mviA0M11 = A0M(c118825ig, c36624HaZ, htzA0G, 44);
            if (mviA0M11 != null && (num4 = mviA0M11.A03) != null) {
                iIntValue6 = num4.intValue();
            }
            MVI mviA0M12 = A0M(c118825ig, c36624HaZ, htzA0G, 44);
            if (mviA0M12 != null && (num3 = mviA0M12.A04) != null) {
                iIntValue5 = num3.intValue();
            }
            i4 = iIntValue6;
        }
        boolean z2 = c118825ig.A05;
        int i5 = android.R.style.Theme.Material.Light.Dialog.Alert;
        if (z2) {
            i5 = android.R.style.Theme.Material.Dialog.Alert;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context, i5);
        builder.setCancelable(z);
        String strA0F = htzA0G.A0F();
        if (strA0F != null) {
            Context context2 = builder.getContext();
            C24750yX.A0C(context2);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 24.0f, C18O.A08(context2));
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 18.0f, C18O.A08(context2));
            TextView textView = new TextView(context2, null, android.R.attr.textAppearanceMedium);
            textView.setText(strA0F);
            HY0.A00();
            textView.setTypeface(AbstractC41133Jci.A00(strA00, 0));
            if (z2) {
                iB7S = iB7S2;
            }
            textView.setTextColor(iB7S);
            textView.setPadding(iApplyDimension, iApplyDimension2, iApplyDimension, 0);
            C0AH.A0I(textView, true);
            builder.setCustomTitle(textView);
        }
        String strA0E = htzA0G.A0E();
        if (strA0E != null) {
            builder.setMessage(strA0E);
        }
        MVI mviA0M13 = A0M(c118825ig, c36624HaZ, htzA0G, 36);
        if (mviA0M13 != null) {
            builder.setPositiveButton(mviA0M13.A02, mviA0M13.A00);
        }
        MVI mviA0M14 = A0M(c118825ig, c36624HaZ, htzA0G, 38);
        if (mviA0M14 != null) {
            builder.setNegativeButton(mviA0M14.A02, mviA0M14.A00);
        }
        MVI mviA0M15 = A0M(c118825ig, c36624HaZ, htzA0G, 44);
        if (mviA0M15 != null) {
            builder.setNeutralButton(mviA0M15.A02, mviA0M15.A00);
        }
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.show();
        if (mviA0M13 != null && (button3 = alertDialogCreate.getButton(-1)) != null) {
            if (iIntValue == -1 || (i3 = iIntValue2) == -1) {
                String str = mviA0M13.A05;
                if (C24750yX.areEqual(str, "cancel")) {
                    iIntValue = iAwF3;
                    if (z2) {
                        iIntValue = iAwF4;
                    }
                } else if (C24750yX.areEqual(str, "destructive")) {
                    iIntValue = iAmk;
                    if (z2) {
                        iIntValue = iAmk2;
                    }
                } else {
                    iIntValue = iAwF;
                    if (z2) {
                        iIntValue = iAwF2;
                    }
                }
                button3.setTextColor(iIntValue);
                sparseArray3 = mviA0M13.A01;
                if (sparseArray3 != null) {
                    int size = sparseArray3.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        int iKeyAt = sparseArray3.keyAt(i6);
                        button3.setTag(iKeyAt, sparseArray3.get(iKeyAt));
                    }
                }
            } else {
                if (z2) {
                    iIntValue = i3;
                }
                if (iIntValue == -1) {
                }
                button3.setTextColor(iIntValue);
                sparseArray3 = mviA0M13.A01;
                if (sparseArray3 != null) {
                }
            }
        }
        if (mviA0M14 != null && (button2 = alertDialogCreate.getButton(-2)) != null) {
            if (iIntValue3 == -1 || (i2 = iIntValue4) == -1) {
                String str2 = mviA0M14.A05;
                if (C24750yX.areEqual(str2, "cancel")) {
                    iIntValue3 = iAwF3;
                    if (z2) {
                        iIntValue3 = iAwF4;
                    }
                } else if (C24750yX.areEqual(str2, "destructive")) {
                    iIntValue3 = iAmk;
                    if (z2) {
                        iIntValue3 = iAmk2;
                    }
                } else {
                    iIntValue3 = iAwF;
                    if (z2) {
                        iIntValue3 = iAwF2;
                    }
                }
                button2.setTextColor(iIntValue3);
                sparseArray2 = mviA0M14.A01;
                if (sparseArray2 != null) {
                    int size2 = sparseArray2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        int iKeyAt2 = sparseArray2.keyAt(i7);
                        button2.setTag(iKeyAt2, sparseArray2.get(iKeyAt2));
                    }
                }
            } else {
                if (z2) {
                    iIntValue3 = i2;
                }
                if (iIntValue3 == -1) {
                }
                button2.setTextColor(iIntValue3);
                sparseArray2 = mviA0M14.A01;
                if (sparseArray2 != null) {
                }
            }
        }
        if (mviA0M15 != null && (button = alertDialogCreate.getButton(-3)) != null) {
            if (i4 == -1 || (i = iIntValue5) == -1) {
                String str3 = mviA0M15.A05;
                if (C24750yX.areEqual(str3, "cancel")) {
                    if (!z2) {
                        iAwF4 = iAwF3;
                    }
                } else if (C24750yX.areEqual(str3, "destructive")) {
                    if (!z2) {
                        iAmk2 = iAmk;
                    }
                    iAwF4 = iAmk2;
                } else {
                    if (!z2) {
                        iAwF2 = iAwF;
                    }
                    iAwF4 = iAwF2;
                }
                i4 = iAwF4;
                button.setTextColor(i4);
                sparseArray = mviA0M15.A01;
                if (sparseArray != null) {
                    int size3 = sparseArray.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        int iKeyAt3 = sparseArray.keyAt(i8);
                        button.setTag(iKeyAt3, sparseArray.get(iKeyAt3));
                    }
                }
            } else {
                if (z2) {
                    i4 = i;
                }
                if (i4 == -1) {
                }
                button.setTextColor(i4);
                sparseArray = mviA0M15.A01;
                if (sparseArray != null) {
                }
            }
        }
        return null;
    }

    public static Object A1w(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, Map map) {
        try {
            try {
                Iterator itA12 = AnonymousClass001.A12(map);
                HY0.A00();
                C42749KJw c42749KJw = new C42749KJw(c36624HaZ, itA12);
                c42749KJw.BlV();
                C36529HXg c36529HXg = new C36529HXg(null);
                AbstractC11850Vz.A06(c36529HXg.A03, new String[]{"InflateSync"});
                c36529HXg.A01 = "(unknown)";
                HTZ htz = (HTZ) AbstractC36535HXo.A01(c36529HXg, c42749KJw);
                if (interfaceC44543KyP2 != null) {
                    A2b(c36624HaZ, AbstractC44812L6r.A0w(htz), interfaceC44543KyP2, "SuccessCallback");
                }
            } catch (IOException unused) {
                if (interfaceC44543KyP != null) {
                    C44871L9k c44871L9k = C44871L9k.A01;
                    C24750yX.A0D(c44871L9k);
                    A2b(c36624HaZ, c44871L9k, interfaceC44543KyP, "FailureCallback");
                }
            }
            return null;
        } finally {
            AbstractC40851qU.A00();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0042 A[Catch: MLP -> 0x0077, TryCatch #0 {MLP -> 0x0077, blocks: (B:32:0x0002, B:33:0x0006, B:34:0x0009, B:35:0x001a, B:41:0x002b, B:47:0x003e, B:49:0x0042, B:51:0x0046, B:53:0x006b, B:37:0x001e, B:44:0x0034), top: B:57:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A1x(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str) throws MLP {
        String str2;
        String str3;
        C118825ig c118825ig;
        Context context;
        try {
            switch (str.hashCode()) {
                case 3134569:
                    str3 = "fb4a";
                    if (str.equals(str3)) {
                        str2 = SignInWithGoogleFetchHelper.FB4A_CLIENT_ID;
                        c118825ig = c36624HaZ.A03;
                        if (c118825ig != null || (context = c118825ig.A00) == null) {
                            AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP, C05A.A0E(), 0);
                            return null;
                        }
                        L9u l9u = new L9u(c36624HaZ, interfaceC44543KyP, 0);
                        AnonymousClass469 anonymousClass469ListeningDecorator = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
                        ListenableFuture listenableFutureSubmit = anonymousClass469ListeningDecorator.submit(new OHQ(str2, context, 1));
                        anonymousClass469ListeningDecorator.shutdown();
                        C24750yX.A0F(listenableFutureSubmit);
                        C1E6.A0E(l9u, listenableFutureSubmit, context.getMainExecutor());
                        return null;
                    }
                    throw new MLP(AbstractC10760Rg.A0k("This app:", str, AnonymousClass000.A00(22)));
                case 3228747:
                    if (str.equals("ig4a")) {
                        str2 = "894032761246-7f5ii0dscmtvqu9lcs7bquii0vb6ddc8.apps.googleusercontent.com";
                        c118825ig = c36624HaZ.A03;
                        if (c118825ig != null) {
                            break;
                        }
                        AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP, C05A.A0E(), 0);
                        return null;
                    }
                    throw new MLP(AbstractC10760Rg.A0k("This app:", str, AnonymousClass000.A00(22)));
                case 3354638:
                    str3 = "mn4a";
                    if (str.equals(str3)) {
                    }
                    throw new MLP(AbstractC10760Rg.A0k("This app:", str, AnonymousClass000.A00(22)));
                case 1646515095:
                    if (str.equals("fblite4a")) {
                        str2 = "37858054444-61gu2sctvhvn7tphd98vjuilkbq2aqvf.apps.googleusercontent.com";
                        c118825ig = c36624HaZ.A03;
                        if (c118825ig != null) {
                        }
                        AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP, C05A.A0E(), 0);
                        return null;
                    }
                    throw new MLP(AbstractC10760Rg.A0k("This app:", str, AnonymousClass000.A00(22)));
                default:
                    throw new MLP(AbstractC10760Rg.A0k("This app:", str, AnonymousClass000.A00(22)));
            }
        } catch (MLP unused) {
            AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP, C05A.A0E(), 0);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.HaZ] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.KyP] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.KyP] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.KyP] */
    public static Object A1y(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str, String str2) throws C267316i, KeyStoreException {
        NF7 nf7 = (NF7) AbstractC272018e.A05(132355);
        C24750yX.A0G(str, 3);
        try {
            c36624HaZ = interfaceC44543KyP;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            c03gA0x.element = "";
            C0M4 c0m4 = nf7.A03.A00;
            if (((AbstractC267216h) c0m4.get()).A01()) {
                c03gA0x.element = ((AbstractC267216h) c0m4.get()).A00();
            }
            if (str2 == null || !str2.equals(c03gA0x.element)) {
                if (((AbstractC267216h) c0m4.get()).A01()) {
                    try {
                        ((AbstractC267216h) c0m4.get()).A00.A00.deleteEntry("w6CmevIyM/PL6Q5uUDw=");
                    } catch (GeneralSecurityException e) {
                        throw new C267316i("Unable to delete key", e);
                    }
                }
                ECH.A18(nf7.A01).execute(new OFP(nf7, c36624HaZ, c36624HaZ, c03gA0x, Base64.decode(str, 0)));
                return null;
            }
        } catch (C267316i e2) {
            NF7.A00(c36624HaZ, c36624HaZ, AbstractC10760Rg.A1C("KeyAttestationException: ", e2));
        } catch (Exception e3) {
            NF7.A00(c36624HaZ, c36624HaZ, AbstractC10760Rg.A1C("Exception: ", e3));
            C273418w.A06(nf7.A02).softReport("CaaAppAttestationHelper", e3);
            return null;
        }
        return null;
    }

    public static Object A1z(C36624HaZ c36624HaZ, Integer num, HTZ htz, C46090Lpv c46090Lpv, boolean z, Object obj, String str, Context context, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, int i, boolean z2) throws JSONException {
        PasskeyService passkeyService = new PasskeyService(context, c36624HaZ, interfaceC44543KyP4, interfaceC44543KyP3, interfaceC44543KyP2, interfaceC44543KyP, C05A.A0D(new C03R(i != 0 ? "prefer_immediately_available_credentials" : "device_key_signature", Boolean.valueOf(z2)), new C03R(C0RG.A01.intValue() != 0 ? "prefer_immediately_available_credentials" : "device_key_signature", Boolean.valueOf(z))));
        String strA07 = passkeyService.A07(context, str, null, htz.getBoolean(49, false));
        List listAwH = htz.AwH(35);
        C24750yX.A0C(listAwH);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("challenge", strA07).put("timeout", 1800000).put("userVerification", "required").put("rpId", obj);
        if (!listAwH.isEmpty()) {
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            ArrayList arrayListA1R = AnonymousClass177.A1R(listAwH);
            Iterator it = listAwH.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(AnonymousClass001.A15().put("id", it.next()).put("type", "public-key"));
            }
            Iterator it2 = arrayListA1R.iterator();
            while (it2.hasNext()) {
                jSONArrayA12.put(it2.next());
            }
            jSONObject.put("allowCredentials", jSONArrayA12);
        }
        if (c46090Lpv != null) {
            AbstractC47101McJ.A00(AbstractC44812L6r.A16(c46090Lpv.A00.A00), jSONObject);
        }
        String string = jSONObject.toString();
        C24750yX.A0C(string);
        List listSingletonList = Collections.singletonList(new C44959LEi(string, C18170lm.A00));
        C24750yX.A0C(listSingletonList);
        AbstractC42681u7.A02(null, null, new C22389Akp(passkeyService, new LEU(null, listSingletonList, z), c46090Lpv, (InterfaceC09350Kg) null, 30), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 3);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A20(C36624HaZ c36624HaZ, String str, InterfaceC44543KyP interfaceC44543KyP) {
        Integer num;
        Context context;
        Integer num2;
        String str2;
        try {
            String strA0t = AbstractC93754aD.A0t(str);
            if (strA0t.equals("ADS_TRACKING")) {
                num = C0RG.A00;
            } else if (strA0t.equals("LOCATION")) {
                num = C0RG.A01;
            } else {
                if (!strA0t.equals("NFC")) {
                    throw AnonymousClass001.A0L(strA0t);
                }
                num = C0RG.A0C;
            }
        } catch (IllegalArgumentException unused) {
            num = null;
        }
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null || (context = c118825ig.A00) == null) {
            return null;
        }
        AbstractC272018e.A07(context, 131451);
        if (num == null) {
            num2 = C0RG.A00;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                Object systemService = ((ND5) C28231Dh.A01(context, 131450)).A00.getSystemService("location");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                num2 = ((LocationManager) systemService).isLocationEnabled() ? C0RG.A00 : C0RG.A01;
            } else if (iIntValue == 0) {
                num2 = C0RG.A0C;
            }
        }
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        switch (num2.intValue()) {
            case 0:
                str2 = "os_granted";
                break;
            case 1:
                str2 = "os_restricted";
                break;
            default:
                str2 = "status_error";
                break;
        }
        AbstractC44812L6r.A1S(c36624HaZ, c36443HSzA0Y, interfaceC44543KyP, str2, 0);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A21(C36624HaZ c36624HaZ, String str, InterfaceC44543KyP interfaceC44543KyP, String str2) {
        Integer numA0Q;
        Integer numA0P;
        Context context;
        boolean z = false;
        try {
            numA0Q = A0Q(AbstractC93754aD.A0t(str2));
        } catch (IllegalArgumentException unused) {
            numA0Q = null;
        }
        try {
            numA0P = A0P(AbstractC93754aD.A0t(str));
        } catch (IllegalArgumentException unused2) {
            numA0P = null;
        }
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig != null && (context = c118825ig.A00) != null) {
            Activity activityA07 = AbstractC44812L6r.A07(context);
            if (activityA07 == null || numA0Q == null || numA0P == null) {
                AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP, MI3.A0A.state, 0);
                return null;
            }
            MX2 mx2 = (MX2) AbstractC272018e.A07(context, 131451);
            int iIntValue = numA0Q.intValue();
            if (iIntValue == 0) {
                C28231Dh.A01(activityA07, 131450);
                L77 l77 = (L77) C273418w.A0D(mx2.A01);
                C24750yX.A0G(l77, 0);
                z = !l77.A06(activityA07, numA0P == C0RG.A00 ? "android.permission.ACCESS_FINE_LOCATION" : "android.permission.ACCESS_COARSE_LOCATION");
            } else if (iIntValue == 1) {
                C28231Dh.A01(activityA07, 131450);
                L77 l772 = (L77) C273418w.A0D(mx2.A01);
                C24750yX.A0G(l772, 0);
                if (l772.A06(activityA07, AbstractC93724aA.A00(123))) {
                    z = false;
                    if (!l772.A06(activityA07, numA0P == C0RG.A00 ? "android.permission.ACCESS_FINE_LOCATION" : "android.permission.ACCESS_COARSE_LOCATION")) {
                    }
                } else {
                    z = true;
                }
            }
            C48332MzS c48332MzS = new C48332MzS(c36624HaZ, interfaceC44543KyP, z);
            if (iIntValue == 0) {
                ND5.A01(c48332MzS, (ND5) C28231Dh.A01(activityA07, 131450), numA0P, false);
                return null;
            }
            if (iIntValue == 1) {
                ND5.A01(c48332MzS, (ND5) C28231Dh.A01(activityA07, 131450), numA0P, true);
                return null;
            }
        }
        return null;
    }

    public static Object A22(C36624HaZ c36624HaZ, String str, InterfaceC44543KyP interfaceC44543KyP, String str2) {
        Integer numA0Q;
        Integer numA0P;
        try {
            numA0Q = A0Q(AbstractC93754aD.A0t(str2));
        } catch (IllegalArgumentException unused) {
            numA0Q = null;
        }
        try {
            numA0P = A0P(AbstractC93754aD.A0t(str));
        } catch (IllegalArgumentException unused2) {
            numA0P = null;
        }
        C118825ig c118825ig = c36624HaZ.A03;
        Context context = c118825ig != null ? c118825ig.A00 : null;
        MI3 mi3A00 = MI3.A0A;
        if (context != null && numA0Q != null && numA0P != null) {
            AbstractC272018e.A07(context, 131451);
            int iIntValue = numA0Q.intValue();
            mi3A00 = iIntValue != 0 ? iIntValue != 1 ? MI3.A08 : ND5.A00((ND5) C28231Dh.A01(context, 131450), numA0P, true) : ND5.A00((ND5) C28231Dh.A01(context, 131450), numA0P, false);
        }
        AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyP, mi3A00.state, 0);
        return null;
    }

    public static Object A23(C36624HaZ c36624HaZ, List list) throws IOException {
        byte[] byteArray;
        FTq fTq = (FTq) C273318u.A05(AbstractC44953LDy.A01(c36624HaZ).A00, 98775);
        InterfaceC44543KyP interfaceC44543KyPA0K = A0K(list, 0);
        if (interfaceC44543KyPA0K == null) {
            throw AnonymousClass001.A0P("GetGoogleSafetyNetToken requires callback argument");
        }
        list.get(1);
        FU0 fu0 = (FU0) AbstractC93744aC.A0f(fTq.A00, 98776);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(fTq.A01);
        C47907MqH c47907MqH = new C47907MqH(c36624HaZ, interfaceC44543KyPA0K);
        Context context = fu0.A00;
        long jA06 = AnonymousClass001.A06();
        String strA0l = XplatRemoteAsset.UNKNOWN;
        StringBuilder sbA0n = AnonymousClass001.A0n(XplatRemoteAsset.UNKNOWN);
        sbA0n.append('|');
        sbA0n.append(jA06);
        String strA0g = AnonymousClass001.A0g(sbA0n, '|');
        byte[] bArr = new byte[24];
        AbstractC44811L6q.A1T(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(AbstractC44812L6r.A1Z(strA0g));
            byteArrayOutputStream.write(bArr);
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            AbstractC19000nL.A04("SafetyNetAttestation", "Failed to create nonce for SafetyNet attestation", e);
            byteArray = null;
        }
        C24750yX.A0F(context);
        C24750yX.A0G(context, 0);
        if (byteArray != null) {
            strA0l = AbstractC44811L6q.A0l(byteArray);
        }
        int iA00 = AbstractC93744aC.A00(context);
        if (iA00 != 0) {
            AtomicBoolean atomicBoolean = GooglePlayServicesUtil.A02;
            C24750yX.A0C(ConnectionResult.A00(iA00));
            C24750yX.A0F(strA0l);
            C24750yX.A0G(strA0l, 1);
            C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
            c36443HSzA0Y.A02("FAILED");
            c36443HSzA0Y.A04(strA0l, 1);
            AbstractC36680HbT.A00(c47907MqH.A00, AbstractC44810L6p.A0a(c36443HSzA0Y, null, 2), c47907MqH.A01);
            return null;
        }
        System.currentTimeMillis();
        C24750yX.A0F(strA0l);
        M84 m84 = new M84(context, null, AbstractC47612MlH.A02, new C33561cF(Looper.getMainLooper(), new C33571cG()));
        C24750yX.A0F(byteArray);
        L7H l7h = m84.A05;
        MDK mdk = new MDK(l7h, byteArray);
        l7h.A0B(mdk);
        C49890O2r c49890O2r = new C49890O2r(new M8I());
        OSL osl = AbstractC47529Mjr.A00;
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        mdk.A04(new O2K(mdk, c49890O2r, osl, anonymousClass415));
        AnonymousClass416 anonymousClass416 = anonymousClass415.A00;
        anonymousClass416.A03(new C49906O3o(new C22481AmL(strA0l, c47907MqH, 37), 5), C41O.A00);
        anonymousClass416.A0A(new C49901O3d(c47907MqH, strA0l));
        return null;
    }

    public static final Object A24(C44871L9k c44871L9k) {
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
        C118825ig c118825ig = (C118825ig) objA02;
        C24750yX.A0G(c118825ig, 0);
        C476427v c476427v = (C476427v) C272118f.A01(67668);
        C49299Nle c49299Nle = new C49299Nle();
        c49299Nle.A00 = c118825ig;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c476427v.A03(c49299Nle);
        return null;
    }

    public static final Object A25(C44871L9k c44871L9k) {
        Object objA00 = c44871L9k.A00();
        C24750yX.A0K(objA00, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
        C118825ig c118825ig = (C118825ig) objA00;
        String strA2P = A2P(c44871L9k, 1);
        AbstractC93754aD.A1N(c118825ig, strA2P, 1);
        JSONObject jSONObjectA18 = C18N.A18(strA2P);
        C476427v c476427v = (C476427v) C272118f.A01(67668);
        C49301Nlg c49301Nlg = new C49301Nlg();
        c49301Nlg.A00 = c118825ig;
        c49301Nlg.A01 = jSONObjectA18;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c476427v.A03(c49301Nlg);
        return null;
    }

    public static final Object A26(C44871L9k c44871L9k) throws NumberFormatException {
        Throwable mly;
        Object objA00 = c44871L9k.A00();
        C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA00;
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) objA01;
        String strA2O = A2O(c44871L9k, 2);
        C47829Mow c47829Mow = (C47829Mow) AbstractC272018e.A05(131712);
        C24750yX.A0I(str, str2);
        C24750yX.A0G(strA2O, 2);
        int i = 0;
        while (true) {
            if (i >= str2.length()) {
                int i2 = Integer.parseInt(str2);
                C46691MLv c46691MLv = new C46691MLv(strA2O);
                c46691MLv.code = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mly = c46691MLv;
                break;
            }
            if (Character.isDigit(str2.charAt(i))) {
                i++;
            } else {
                mly = str2.equals("ERROR_OUTCOME") ? new MLY(strA2O) : new MLZ(strA2O, null);
            }
        }
        NMy.A01(c47829Mow, str, mly);
        return null;
    }

    public static Object A27(C44871L9k c44871L9k, LBO lbo, C36624HaZ c36624HaZ) {
        List list = c44871L9k.A00;
        String str = (String) A2K(list, 1);
        int iA01 = AnonymousClass001.A01(A2K(list, 2));
        long jA07 = AnonymousClass001.A07(A2K(list, 3));
        String str2 = (String) AbstractC93744aC.A0g(list, 4);
        C24750yX.A0C(list.get(5));
        String str3 = (String) AbstractC93744aC.A0g(list, 6);
        C24750yX.A0C(list.get(7));
        String str4 = (String) AbstractC93744aC.A0g(list, 8);
        String str5 = (String) AbstractC93744aC.A0g(list, 9);
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 10);
        InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 11);
        InterfaceC44543KyP interfaceC44543KyPA003 = LDQ.A00(c44871L9k, 12);
        InterfaceC44543KyP interfaceC44543KyPA004 = LDQ.A00(c44871L9k, 13);
        FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
        C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(fbUserSessionA00, 16585);
        C48276MyT c48276MyT = (C48276MyT) AbstractC29061Hl.A06(fbUserSessionA00, 131732);
        String strA00 = c48276MyT.A00(str, "recipient_name");
        String strA002 = c48276MyT.A00(str, "recipient_id");
        String strValueOf = String.valueOf(jA07);
        N90.A00(c4gj, lbo);
        C46254Lv6 c46254Lv6 = new C46254Lv6(c4gj, lbo, c36624HaZ, interfaceC44543KyPA00, interfaceC44543KyPA004, interfaceC44543KyPA002, interfaceC44543KyPA003, strValueOf, strA00, 0);
        Map map = lbo.A00;
        map.put("SendPaymentArmadilloImplementation", c46254Lv6);
        AbstractC63362tn abstractC63362tn = (AbstractC63362tn) map.get("SendPaymentArmadilloImplementation");
        if (abstractC63362tn != null) {
            AbstractC45281yp.A00(abstractC63362tn, c4gj);
        }
        if (str4.length() == 0) {
            str4 = null;
        }
        C46264LvG c46264LvG = new C46264LvG(c4gj);
        Long lA0c = C18O.A0c(strA002);
        Long lA0c2 = C18O.A0c(str3);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.2f", Double.valueOf(iA01 / 100.0d));
        C24750yX.A0C(strLocaleSafe);
        Long lValueOf = Long.valueOf(jA07);
        L7P l7p = new L7P(c4gj, lbo, 17);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46264LvG);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, l7p);
        if (!interfaceExecutorC879147rA0I.CtE(new NsZ(mailboxFutureImplA06, c46264LvG, lA0c, lA0c2, lValueOf, strLocaleSafe, str4, str2, str5))) {
            mailboxFutureImplA06.A08();
        }
        return null;
    }

    public static Object A28(C44871L9k c44871L9k, LBO lbo, C36624HaZ c36624HaZ) {
        List list = c44871L9k.A00;
        String str = (String) A2K(list, 1);
        int iA01 = AnonymousClass001.A01(A2K(list, 2));
        long jA07 = AnonymousClass001.A07(A2K(list, 3));
        String str2 = (String) AbstractC93744aC.A0g(list, 4);
        C24750yX.A0C(list.get(5));
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 6);
        InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 7);
        InterfaceC44543KyP interfaceC44543KyPA003 = LDQ.A00(c44871L9k, 8);
        InterfaceC44543KyP interfaceC44543KyPA004 = LDQ.A00(c44871L9k, 9);
        FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
        C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(fbUserSessionA00, 16585);
        C48276MyT c48276MyT = (C48276MyT) AbstractC29061Hl.A06(fbUserSessionA00, 131732);
        String strA00 = c48276MyT.A00(str, "recipient_name");
        String strA002 = c48276MyT.A00(str, "recipient_id");
        String strValueOf = String.valueOf(jA07);
        N91.A00(c4gj, lbo);
        C46254Lv6 c46254Lv6 = new C46254Lv6(c4gj, lbo, c36624HaZ, interfaceC44543KyPA002, interfaceC44543KyPA003, interfaceC44543KyPA004, interfaceC44543KyPA00, strValueOf, strA00, 1);
        Map map = lbo.A00;
        map.put("SendRequestArmadilloImplementation", c46254Lv6);
        AbstractC63362tn abstractC63362tn = (AbstractC63362tn) map.get("SendRequestArmadilloImplementation");
        if (abstractC63362tn != null) {
            AbstractC45281yp.A00(abstractC63362tn, c4gj);
        }
        C46264LvG c46264LvG = new C46264LvG(c4gj);
        Long lA0c = C18O.A0c(strA002);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.2f", Double.valueOf(iA01 / 100.0d));
        C24750yX.A0C(strLocaleSafe);
        Long lValueOf = Long.valueOf(jA07);
        L7P l7p = new L7P(c4gj, lbo, 18);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46264LvG);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, l7p);
        if (!interfaceExecutorC879147rA0I.CtE(new GxV(mailboxFutureImplA06, lValueOf, c46264LvG, lA0c, str2, strLocaleSafe, 1))) {
            mailboxFutureImplA06.A08();
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object A29(C44871L9k c44871L9k, C118825ig c118825ig) {
        String strA0G;
        R97 r97;
        float f;
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz = (HTZ) objA02;
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz2 = (HTZ) objA01;
        C24750yX.A0G(htz2, 0);
        String strA0E = htz2.A0E();
        if (strA0E == null) {
            throw AnonymousClass001.A0O();
        }
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxUA01 = HYL.A01(c118825ig, strA0E);
        if (viewOnAttachStateChangeListenerC54165QxUA01 != null) {
            C24750yX.A0G(htz, 0);
            String strA0E2 = htz.A0E();
            if (strA0E2 != null) {
                switch (strA0E2.hashCode()) {
                    case -840405966:
                        if (strA0E2.equals("unmute")) {
                            strA0G = htz.A0G();
                            r97 = viewOnAttachStateChangeListenerC54165QxUA01.A02;
                            if (r97 != null) {
                                if (strA0G == null) {
                                    strA0G = "player_initiated";
                                }
                                f = 1.0f;
                                break;
                            }
                        }
                        break;
                    case 3363353:
                        if (strA0E2.equals("mute")) {
                            strA0G = htz.A0G();
                            r97 = viewOnAttachStateChangeListenerC54165QxUA01.A02;
                            if (r97 != null) {
                                if (strA0G == null) {
                                    strA0G = "player_initiated";
                                }
                                f = 0.0f;
                                break;
                            }
                        }
                        break;
                    case 3443508:
                        if (strA0E2.equals("play")) {
                            viewOnAttachStateChangeListenerC54165QxUA01.A02();
                            return null;
                        }
                        break;
                    case 106440182:
                        if (strA0E2.equals("pause")) {
                            viewOnAttachStateChangeListenerC54165QxUA01.A05(htz.A0G());
                            return null;
                        }
                        break;
                }
                r97.A02.D6m(strA0G, f);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object A2A(C44871L9k c44871L9k, C118825ig c118825ig) {
        R97 r97;
        String str;
        float f;
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
        HTZ htz = (HTZ) objA01;
        C24750yX.A0G(htz, 0);
        String strA0E = htz.A0E();
        if (strA0E == null) {
            throw AnonymousClass001.A0O();
        }
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxUA01 = HYL.A01(c118825ig, strA0E);
        if (viewOnAttachStateChangeListenerC54165QxUA01 != null) {
            String strA2N = A2N(c44871L9k);
            switch (strA2N.hashCode()) {
                case -840405966:
                    if (strA2N.equals("unmute") && (r97 = viewOnAttachStateChangeListenerC54165QxUA01.A02) != null) {
                        str = "player_initiated";
                        f = 1.0f;
                        break;
                    }
                    break;
                case 3363353:
                    if (strA2N.equals("mute") && (r97 = viewOnAttachStateChangeListenerC54165QxUA01.A02) != null) {
                        str = "player_initiated";
                        f = 0.0f;
                        break;
                    }
                    break;
                case 3443508:
                    if (strA2N.equals("play")) {
                        viewOnAttachStateChangeListenerC54165QxUA01.A02();
                        return null;
                    }
                    break;
                case 106440182:
                    if (strA2N.equals("pause")) {
                        viewOnAttachStateChangeListenerC54165QxUA01.A05(null);
                        return null;
                    }
                    break;
            }
            r97.A02.D6m(str, f);
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A2B(C44871L9k c44871L9k, C118825ig c118825ig) {
        Integer num;
        Intent intent;
        String strA00;
        Context context = c118825ig.A00;
        if (context == null) {
            return null;
        }
        String strA0i = AbstractC44811L6q.A0i(c44871L9k.A00, 0);
        if (strA0i == null) {
            num = C0RG.A00;
        } else {
            int iHashCode = strA0i.hashCode();
            if (iHashCode != 108971) {
                if (iHashCode != 595233003) {
                    if (iHashCode == 1843485230 && strA0i.equals("network")) {
                        num = C0RG.A0C;
                    }
                } else if (strA0i.equals("notification")) {
                    num = C0RG.A01;
                }
            } else if (strA0i.equals("nfc")) {
                num = C0RG.A0N;
            }
        }
        int iA0E = AbstractC36436HSr.A0E(num, 1);
        if (iA0E != 0) {
            if (iA0E == 1) {
                strA00 = ECE.A00(429);
            } else if (iA0E != 2) {
                intent = AnonymousClass001.A08("android.settings.NFC_SETTINGS");
            } else {
                strA00 = "android.settings.WIRELESS_SETTINGS";
            }
            intent = AnonymousClass001.A08(strA00);
            intent.putExtra(ECE.A00(49), context.getPackageName());
        } else {
            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null));
        }
        AbstractC44811L6q.A0M().A0B(context, intent);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0064 A[Catch: JSONException -> 0x0086, TryCatch #4 {JSONException -> 0x0086, blocks: (B:379:0x0053, B:381:0x0064, B:383:0x0068, B:385:0x006d, B:387:0x0071, B:388:0x0075, B:390:0x0079, B:392:0x007e, B:394:0x0082), top: B:660:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0075 A[Catch: JSONException -> 0x0086, TryCatch #4 {JSONException -> 0x0086, blocks: (B:379:0x0053, B:381:0x0064, B:383:0x0068, B:385:0x006d, B:387:0x0071, B:388:0x0075, B:390:0x0079, B:392:0x007e, B:394:0x0082), top: B:660:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x058a  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.0kr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A2C(C44871L9k c44871L9k, C36624HaZ c36624HaZ, int i) throws IOException {
        Uri uriA04;
        JUR jur;
        String str;
        DialogC39078Ifp dialogC39078Ifp;
        C51q c51qA0C;
        String[] strArrA00;
        InterfaceC44533KyF m0m;
        NGR ngr;
        boolean z;
        Context context;
        String strAbq;
        InterfaceC44502Kxk interfaceC44502Kxk;
        String strAbq2;
        String strAbp;
        InterfaceC44502Kxk interfaceC44502Kxk2;
        Context context2;
        C62082rd c62082rd;
        C37754Hwu c37754Hwu;
        C0X0 c0x0BH4;
        C0X0 c0x0BH42;
        Fragment fragmentA0a;
        C62082rd c62082rd2;
        C37754Hwu c37754Hwu2;
        InterfaceC44502Kxk interfaceC44502Kxk3;
        C37754Hwu c37754Hwu3;
        InterfaceC44502Kxk interfaceC44502Kxk4;
        C37754Hwu c37754Hwu4;
        InterfaceC44502Kxk interfaceC44502Kxk5;
        switch (i) {
            case 20498:
                jur = (JUR) C272118f.A01(115154);
                L0J l0j = jur.A00;
                if (l0j != null) {
                    l0j.Bt5();
                }
                dialogC39078Ifp = jur.A01;
                if (dialogC39078Ifp != null) {
                    dialogC39078Ifp.dismiss();
                    return null;
                }
                return null;
            case 20499:
                jur = (JUR) C272118f.A01(115154);
                ((C40691qE) C272118f.A01(16691)).A00();
                L0J l0j2 = jur.A00;
                if (l0j2 != null) {
                    l0j2.BxF(jur.A02);
                }
                dialogC39078Ifp = jur.A01;
                if (dialogC39078Ifp != null) {
                }
                return null;
            case 20500:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA00 = C273518x.A00(3);
                jur = (JUR) C272118f.A01(115154);
                String str2 = (String) c44871L9k.A00.get(0);
                if (str2 != null) {
                    try {
                        Intent intentA09 = AbstractC44812L6r.A09(str2);
                        intentA09.putExtra("iab_click_source", AbstractC93724aA.A00(68));
                        ((C06I) C273418w.A0D(c273418wA00)).A02().A0B(abstractC36523HXaA01.A00, intentA09);
                    } catch (IllegalArgumentException e) {
                        e = e;
                        str = "unable to parse the url due to illegal argument";
                        C18960nH.A0Q("ZeroAllowlistedExternalLink", e, str);
                        dialogC39078Ifp = jur.A01;
                        if (dialogC39078Ifp != null) {
                        }
                        return null;
                    } catch (SecurityException e2) {
                        e = e2;
                        str = "unable to parse the url due to security reason";
                        C18960nH.A0Q("ZeroAllowlistedExternalLink", e, str);
                        dialogC39078Ifp = jur.A01;
                        if (dialogC39078Ifp != null) {
                        }
                        return null;
                    }
                }
                dialogC39078Ifp = jur.A01;
                if (dialogC39078Ifp != null) {
                }
                return null;
            case 20628:
                return A1e(c36624HaZ, c44871L9k);
            case 20632:
                AbstractC36523HXa abstractC36523HXaA012 = AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA002 = C27791Ba.A00(abstractC36523HXaA012.A00, 65619);
                String str3 = (String) c44871L9k.A00.get(0);
                if (abstractC36523HXaA012 instanceof LD7) {
                    FragmentActivity fragmentActivityA05 = A05(abstractC36523HXaA012);
                    if (!(fragmentActivityA05 instanceof FbFragmentActivity) || fragmentActivityA05 == null) {
                        c0x0BH42 = null;
                    } else {
                        c0x0BH42 = fragmentActivityA05.BH4();
                        fragmentA0a = c0x0BH42 != null ? c0x0BH42.A0a(C37754Hwu.class.getCanonicalName()) : null;
                        if ((fragmentA0a instanceof C62082rd) && (c62082rd2 = (C62082rd) fragmentA0a) != null && str3 != null) {
                            try {
                                if (AbstractC44810L6p.A0r("userID", C18N.A18(str3)).length() <= 0) {
                                    if ((c62082rd2 instanceof C37754Hwu) && (c37754Hwu4 = (C37754Hwu) c62082rd2) != null && (interfaceC44502Kxk5 = c37754Hwu4.A01) != null) {
                                        interfaceC44502Kxk5.BwY();
                                    }
                                } else if ((c62082rd2 instanceof C37754Hwu) && (c37754Hwu3 = (C37754Hwu) c62082rd2) != null && (interfaceC44502Kxk4 = c37754Hwu3.A01) != null) {
                                    interfaceC44502Kxk4.BwX();
                                }
                            } catch (JSONException unused) {
                                if ((c62082rd2 instanceof C37754Hwu) && (c37754Hwu2 = (C37754Hwu) c62082rd2) != null && (interfaceC44502Kxk3 = c37754Hwu2.A01) != null) {
                                    interfaceC44502Kxk3.BwX();
                                }
                            }
                        }
                        if (c0x0BH42 != null) {
                            c0x0BH42.A1O("start_initial_loading_state", 1);
                        }
                    }
                    if (fragmentA0a instanceof C62082rd) {
                        if (AbstractC44810L6p.A0r("userID", C18N.A18(str3)).length() <= 0) {
                        }
                    }
                    if (c0x0BH42 != null) {
                    }
                }
                ((C49Y) C273418w.A0D(c273418wA002)).Cus("msgr_interop_nux_dismiss");
                return null;
            case 20642:
                List listA07 = ((NjM) C273318u.A05(AbstractC44953LDy.A01(c36624HaZ).A00, 131401)).A07("fx_access__messenger_android_access_library_bloks_native_auth");
                return listA07.isEmpty() ? AnonymousClass001.A0w() : C18N.A0p(listA07);
            case 20647:
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326317993516069L)) {
                    Object objA02 = c44871L9k.A02(0);
                    C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
                    C24750yX.A0K(c44871L9k.A02(1), "null cannot be cast to non-null type kotlin.String");
                    InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 2);
                    C118825ig c118825ig = c36624HaZ.A03;
                    if (c118825ig != null) {
                        Context context3 = c118825ig.A00;
                        C24750yX.A0C(context3);
                        ComponentActivity componentActivity = (ComponentActivity) AnonymousClass039.A00(context3, FragmentActivity.class);
                        if (componentActivity == null) {
                            Log.e("BKBloksFxActionFetchWebAuthDataImpl", "Could not get FragmentActivity from context");
                            AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyPA00, null, 0);
                            return null;
                        }
                        C03G c03gA0x = AbstractC22352AkD.A0x();
                        C071509p c071509p = new C071509p(componentActivity.activityResultRegistry.A02(new C48853NcA(c36624HaZ, interfaceC44543KyPA00, c03gA0x), new C071009j(new LJy(), AbstractC22359AkK.A0q().A06()), "BKBloksFxActionFetchWebAuthDataImpl"));
                        c03gA0x.element = c071509p;
                        c071509p.A01(objA02);
                        return null;
                    }
                    Log.e("BKBloksFxActionFetchWebAuthDataImpl", "Bloks context is null");
                } else {
                    AbstractC36523HXa abstractC36523HXaA013 = AbstractC44953LDy.A01(c36624HaZ);
                    GTB gtbA0W = AbstractC22359AkK.A0W();
                    List list = c44871L9k.A00;
                    String strA0i = AbstractC44811L6q.A0i(list, 0);
                    String strA0i2 = AbstractC44811L6q.A0i(list, 1);
                    InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 2);
                    if (abstractC36523HXaA013 instanceof LD7) {
                        C24750yX.A0F(strA0i);
                        C24750yX.A0F(strA0i2);
                        FragmentActivity fragmentActivityRequireActivity = ((LD7) abstractC36523HXaA013).A01.requireActivity();
                        C24750yX.A0K(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.facebook.base.activity.FbFragmentActivity");
                        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) fragmentActivityRequireActivity;
                        fbFragmentActivity.A5G(new LWL(c36624HaZ, interfaceC44543KyPA002, 2));
                        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(fbFragmentActivity);
                        try {
                            uriA04 = C0C4.A04(strA0i);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                            uriA04 = null;
                        }
                        GTB.A03(fbFragmentActivity, fbFragmentActivity, null, uriA04, fbUserSessionA08, gtbA0W, null, new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A0K, null, null, strA0i, strA0i2, null, null, null, true, false), 2885, false);
                        return null;
                    }
                }
                return null;
            case 20649:
                AbstractC44953LDy.A01(c36624HaZ);
                return ((N24) AbstractC272018e.A05(115622)).A01();
            case 20651:
                AbstractC36523HXa abstractC36523HXaA014 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA014 instanceof LD7) {
                    FragmentActivity fragmentActivityA052 = A05(abstractC36523HXaA014);
                    Fragment fragmentA0a2 = null;
                    if ((fragmentActivityA052 instanceof FbFragmentActivity) && fragmentActivityA052 != null && (c0x0BH4 = fragmentActivityA052.BH4()) != null) {
                        fragmentA0a2 = c0x0BH4.A0a(C37754Hwu.class.getCanonicalName());
                    }
                    if ((fragmentA0a2 instanceof C62082rd) && (c62082rd = (C62082rd) fragmentA0a2) != null && (c62082rd instanceof C37754Hwu) && (c37754Hwu = (C37754Hwu) c62082rd) != null) {
                        ((AbstractC46991MZm) C273418w.A0D(c37754Hwu.A05)).A02();
                    }
                }
                C118825ig c118825ig2 = c36624HaZ.A03;
                if (c118825ig2 != null && (context2 = c118825ig2.A00) != null && (context2 instanceof FragmentActivity)) {
                    ((C40897JXa) C272118f.A01(114920)).A01(AbstractC44810L6p.A07((Activity) context2));
                }
                InterfaceC44543KyP interfaceC44543KyPA0K = A0K(c44871L9k.A00, 0);
                if (interfaceC44543KyPA0K != null) {
                    AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyPA0K);
                    return null;
                }
                return null;
            case 20680:
                AbstractC36523HXa abstractC36523HXaA015 = AbstractC44953LDy.A01(c36624HaZ);
                C24750yX.A0G(abstractC36523HXaA015, 0);
                Object objA022 = c44871L9k.A02(0);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.String");
                String str4 = (String) objA022;
                C24750yX.A0G(str4, 0);
                AbstractC78133k5 abstractC78133k5A00 = AbstractC871143l.A00(str4);
                try {
                    String strAbp2 = "";
                    ?? A0t = C17700kr.A00;
                    C24750yX.A0G(A0t, 2);
                    String strA02 = "";
                    String strA022 = "";
                    EnumC39391nP enumC39391nPA19 = abstractC78133k5A00.A19();
                    EnumC39391nP enumC39391nP = EnumC39391nP.A06;
                    A0t = A0t;
                    if (enumC39391nPA19 != enumC39391nP) {
                        abstractC78133k5A00.A2B();
                    } else {
                        while (true) {
                            EnumC39391nP enumC39391nPA22 = abstractC78133k5A00.A22();
                            EnumC39391nP enumC39391nP2 = EnumC39391nP.A02;
                            if (enumC39391nPA22 != enumC39391nP2) {
                                String strA0q = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                if ("tokenString".equals(strA0q)) {
                                    C24750yX.A0G(AbstractC871143l.A02(abstractC78133k5A00), 0);
                                } else if ("addedAccounts".equals(strA0q)) {
                                    if (abstractC78133k5A00.A19() == EnumC39391nP.A05) {
                                        A0t = AnonymousClass001.A0t();
                                        while (abstractC78133k5A00.A22() != EnumC39391nP.A01) {
                                            try {
                                                FxUnifiedLauncherAddedAccount fxUnifiedLauncherAddedAccount = new FxUnifiedLauncherAddedAccount();
                                                if (abstractC78133k5A00.A19() != enumC39391nP) {
                                                    abstractC78133k5A00.A2B();
                                                } else {
                                                    while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                                        String strA0q2 = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                                        if ("userID".equals(strA0q2)) {
                                                            String strA023 = AbstractC871143l.A02(abstractC78133k5A00);
                                                            C24750yX.A0G(strA023, 0);
                                                            fxUnifiedLauncherAddedAccount.A02 = strA023;
                                                        } else if ("obId".equals(strA0q2)) {
                                                            String strA024 = AbstractC871143l.A02(abstractC78133k5A00);
                                                            C24750yX.A0G(strA024, 0);
                                                            fxUnifiedLauncherAddedAccount.A01 = strA024;
                                                        } else if ("account_type".equals(strA0q2)) {
                                                            String strA025 = AbstractC871143l.A02(abstractC78133k5A00);
                                                            C24750yX.A0G(strA025, 0);
                                                            fxUnifiedLauncherAddedAccount.A00 = strA025;
                                                        }
                                                        abstractC78133k5A00.A2B();
                                                    }
                                                    A0t.add(fxUnifiedLauncherAddedAccount);
                                                }
                                            } catch (Exception e3) {
                                                throw AbstractC871143l.A01(e3);
                                            }
                                        }
                                    } else {
                                        A0t = 0;
                                    }
                                    C24750yX.A0G(A0t, 0);
                                } else if ("userID".equals(strA0q)) {
                                    strA02 = AbstractC871143l.A02(abstractC78133k5A00);
                                    C24750yX.A0G(strA02, 0);
                                } else if ("obId".equals(strA0q)) {
                                    strA022 = AbstractC871143l.A02(abstractC78133k5A00);
                                    C24750yX.A0G(strA022, 0);
                                } else if ("additionalParams".equals(strA0q)) {
                                    C24750yX.A0G(AbstractC871143l.A02(abstractC78133k5A00), 0);
                                }
                                abstractC78133k5A00.A2B();
                                A0t = A0t;
                            }
                        }
                    }
                    if (!A0t.isEmpty() || strA02.length() > 0) {
                        z = true;
                        if (abstractC36523HXaA015 instanceof LD7) {
                            C0X0 c0x0 = ((LD7) abstractC36523HXaA015).A02;
                            C62082rd c62082rd3 = (C62082rd) c0x0.A0a(C37754Hwu.class.getCanonicalName());
                            AbstractC50395OQf abstractC50395OQf = (AbstractC50395OQf) C272118f.A01(115151);
                            C37754Hwu c37754Hwu5 = (C37754Hwu) c62082rd3;
                            try {
                                if (z) {
                                    if (c37754Hwu5 != null && (interfaceC44502Kxk2 = c37754Hwu5.A01) != null) {
                                        interfaceC44502Kxk2.BwY();
                                    }
                                    NKa nKaA00 = abstractC50395OQf.A00();
                                    try {
                                        strAbq2 = abstractC50395OQf.A08().Abq();
                                    } catch (Exception unused3) {
                                        strAbq2 = "";
                                    }
                                    try {
                                        strAbp = abstractC50395OQf.A08().Abp();
                                    } catch (Exception unused4) {
                                        strAbp = "";
                                    }
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    C24750yX.A0G(strAbq2, 0);
                                    C24750yX.A0G(strAbp, 1);
                                    NKa.A00(nKaA00, "client_flow_succeeded", "", strAbq2, strAbp, mapA0w);
                                    abstractC50395OQf.A08().AfH().Bwo();
                                } else {
                                    if (c37754Hwu5 != null && (interfaceC44502Kxk = c37754Hwu5.A01) != null) {
                                        interfaceC44502Kxk.BwX();
                                    }
                                    NKa nKaA002 = abstractC50395OQf.A00();
                                    try {
                                        strAbq = abstractC50395OQf.A08().Abq();
                                    } catch (Exception unused5) {
                                        strAbq = "";
                                    }
                                    try {
                                        strAbp2 = abstractC50395OQf.A08().Abp();
                                    } catch (Exception unused6) {
                                    }
                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                    C24750yX.A0G(strAbq, 1);
                                    C24750yX.A0G(strAbp2, 2);
                                    NKa.A00(nKaA002, "client_flow_failed", "Client Flow Interrupted", strAbq, strAbp2, mapA0w2);
                                    abstractC50395OQf.A08().AfH().Bwn();
                                }
                            } catch (NullPointerException unused7) {
                            }
                            c0x0.A1O("start_initial_loading_state", 1);
                            C118825ig c118825ig3 = c36624HaZ.A03;
                            if (c118825ig3 != null && (context = c118825ig3.A00) != null) {
                                ((C49Y) C28231Dh.A01(context, 65619)).Cus("msgr_interop_nux_dismiss");
                                return null;
                            }
                        }
                    } else {
                        z = false;
                        if (strA022.length() > 0) {
                        }
                        if (abstractC36523HXaA015 instanceof LD7) {
                        }
                    }
                    return null;
                } catch (Exception e4) {
                    throw AbstractC871143l.A01(e4);
                }
            case 20682:
                C4KO c4ko = (C4KO) C272118f.A01(67719);
                List list2 = c44871L9k.A00;
                Object obj = list2.get(0);
                C24750yX.A0C(obj);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    if ((obj2 instanceof HashMap) && obj2 != null) {
                        arrayList.add(obj2);
                    }
                }
                Object obj3 = list2.get(1);
                CallerContext callerContext = C48520N8n.A00;
                C24750yX.A0D(callerContext);
                C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
                c4ko.A0B(callerContext, FxCalAccountLinkageInfo.Companion.A01(arrayList, C2WR.A03));
                if (obj3 != null) {
                    InterfaceC44543KyP interfaceC44543KyP = ((LDQ) obj3).A00;
                    C24750yX.A0C(interfaceC44543KyP);
                    AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP);
                    return null;
                }
                return null;
            case 20684:
                CallerContext callerContextA0B = CallerContext.A0B("MSGBloksUpdateClientServiceCacheImplementation");
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
                List<Map> list3 = (List) objA023;
                InterfaceC44543KyP interfaceC44543KyPA01 = LDQ.A01(c44871L9k.A00.get(1));
                C118825ig c118825ig4 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig4, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                C24750yX.A0C(c118825ig4.A00);
                JBC jbc = (JBC) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 82334);
                try {
                    C24750yX.A0G(list3, 0);
                    int iA00 = C03S.A00(AnonymousClass177.A1Q(list3, 10));
                    if (iA00 < 16) {
                        iA00 = 16;
                    }
                    LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
                    for (Map map : list3) {
                        String strA00 = AnonymousClass000.A00(80);
                        Object obj4 = map.get(strA00);
                        if (!(obj4 instanceof String) || AbstractC18130li.A0Q((CharSequence) obj4)) {
                            throw C18N.A0k();
                        }
                        if (C24750yX.areEqual(map.keySet(), C18N.A13(strA00))) {
                            ngr = null;
                        } else {
                            Object obj5 = map.get("service_status");
                            if (!(obj5 instanceof String) || AbstractC18130li.A0Q((CharSequence) obj5)) {
                                throw AnonymousClass001.A0P("Check failed.");
                            }
                            Object obj6 = map.get("identity_mapping_with_obid");
                            if (!(obj6 instanceof Map)) {
                                throw AnonymousClass001.A0P("Check failed.");
                            }
                            Object obj7 = map.get("extra_client_cache_data");
                            if (!(obj7 instanceof Map)) {
                                throw AnonymousClass001.A0P("Check failed.");
                            }
                            String str5 = (String) obj5;
                            Map map2 = (Map) obj6;
                            ArrayList arrayListA11 = ECH.A11(map2);
                            Iterator itA12 = AnonymousClass001.A12(map2);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                Object key = entryA13.getKey();
                                Object value = entryA13.getValue();
                                if (!(key instanceof Long)) {
                                    throw AnonymousClass001.A0P("Check failed.");
                                }
                                if (!(value instanceof Map)) {
                                    throw AnonymousClass001.A0P("Check failed.");
                                }
                                String strValueOf = String.valueOf(AnonymousClass001.A07(key));
                                Map map3 = (Map) value;
                                ArrayList arrayListA112 = ECH.A11(map3);
                                Iterator itA122 = AnonymousClass001.A12(map3);
                                while (itA122.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                    Object value2 = entryA132.getValue();
                                    C24750yX.A0K(value2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                    Map map4 = (Map) value2;
                                    String strValueOf2 = String.valueOf(entryA132.getKey());
                                    Object obj8 = map4.get("identity_type");
                                    C24750yX.A0K(obj8, "null cannot be cast to non-null type kotlin.String");
                                    Object obj9 = map4.get("obfuscated_identity_id");
                                    C24750yX.A0K(obj9, "null cannot be cast to non-null type kotlin.String");
                                    arrayListA112.add(new NGQ(strValueOf2, (String) obj8, (String) obj9, C17700kr.A00));
                                }
                                arrayListA11.add(new NGJ(strValueOf, arrayListA112));
                            }
                            HashMap mapA0w3 = AnonymousClass001.A0w();
                            Iterator itA123 = AnonymousClass001.A12((Map) obj7);
                            while (itA123.hasNext()) {
                                Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                                Object key2 = entryA133.getKey();
                                C24750yX.A0K(key2, "null cannot be cast to non-null type kotlin.String");
                                Object value3 = entryA133.getValue();
                                C24750yX.A0K(value3, "null cannot be cast to non-null type kotlin.String");
                                mapA0w3.put(key2, value3);
                            }
                            ngr = new NGR(str5, mapA0w3, arrayListA11, System.currentTimeMillis());
                        }
                        linkedHashMapA0s.put(obj4, ngr);
                    }
                    String strA002 = AbstractC76793hO.A00(80);
                    C24750yX.A0F(callerContextA0B);
                    jbc.A07(callerContextA0B, strA002, linkedHashMapA0s);
                    AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyPA01);
                    return null;
                } catch (IllegalStateException e5) {
                    AbstractC36971HgL.A03(AbstractC56223RyW.A00(115), e5);
                    return null;
                }
            case 20694:
                AbstractC36523HXa abstractC36523HXaA016 = AbstractC44953LDy.A01(c36624HaZ);
                if (abstractC36523HXaA016 instanceof LD7) {
                    FragmentActivity fragmentActivityA053 = A05(abstractC36523HXaA016);
                    if (fragmentActivityA053 instanceof FbFragmentActivity) {
                        Object objA0e = AbstractC44810L6p.A0e(c44871L9k, 4);
                        if (objA0e instanceof String) {
                            if (C24750yX.areEqual(objA0e, "CAMERA")) {
                                Context context4 = abstractC36523HXaA016.A00;
                                FbFragmentActivity fbFragmentActivity2 = (FbFragmentActivity) fragmentActivityA053;
                                C24750yX.A0G(fbFragmentActivity2, 2);
                                c51qA0C = ((C186188pa) AbstractC272018e.A05(135)).A0C(fbFragmentActivity2);
                                strArrA00 = new String[]{"android.permission.CAMERA"};
                                m0m = new M0j(context4, fbFragmentActivity2, c51qA0C, c36624HaZ, c44871L9k);
                            } else if (C24750yX.areEqual(objA0e, AbstractC76793hO.A00(308))) {
                                Context context5 = abstractC36523HXaA016.A00;
                                C24750yX.A0G(fragmentActivityA053, 2);
                                c51qA0C = ((C186188pa) AbstractC272018e.A05(135)).A0C(fragmentActivityA053);
                                strArrA00 = AbstractC105624xc.A00(context5, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                                m0m = new M0m(2, context5, fragmentActivityA053, c36624HaZ, c44871L9k);
                            }
                            c51qA0C.AHf(m0m, strArrA00);
                            return null;
                        }
                    }
                }
                return null;
            default:
                return A1h(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:456:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x06d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A2D(C44871L9k c44871L9k, C36624HaZ c36624HaZ, int i) {
        String strA0e;
        Context context;
        String str;
        Map map;
        boolean z;
        C78353kW c78353kW;
        SettableFuture settableFuture;
        ListenableFuture listenableFutureA03;
        String strA0V;
        String string;
        String string2;
        Integer num;
        String strA0E;
        switch (i) {
            case 20056:
                UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
                Object objA00 = c44871L9k.A00();
                C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue = ((Number) objA00).intValue();
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue2 = ((Number) objA01).intValue();
                Object obj = c44871L9k.A00.get(2);
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                Map mapA02 = C07260Aa.A02(obj);
                if (mapA02 != null) {
                    long jGenerateFlowId = userFlowLogger.generateFlowId(iIntValue, iIntValue2);
                    Iterator itA12 = AnonymousClass001.A12(mapA02);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        Object value = entryA13.getValue();
                        if (value instanceof Number) {
                            userFlowLogger.flowAnnotate(jGenerateFlowId, AnonymousClass001.A0j(entryA13), AnonymousClass001.A01(entryA13.getValue()));
                        } else {
                            boolean z2 = value instanceof Boolean;
                            String strA0j = AnonymousClass001.A0j(entryA13);
                            Object value2 = entryA13.getValue();
                            if (z2) {
                                userFlowLogger.flowAnnotate(jGenerateFlowId, strA0j, AnonymousClass001.A1U(value2));
                            } else {
                                userFlowLogger.flowAnnotate(jGenerateFlowId, strA0j, LDT.A00(value2));
                            }
                        }
                    }
                }
                return null;
            case 20059:
                UserFlowLogger userFlowLogger2 = (UserFlowLogger) C272118f.A01(65687);
                Object objA02 = c44871L9k.A02(0);
                C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue3 = ((Number) objA02).intValue();
                Object objA022 = c44871L9k.A02(1);
                C24750yX.A0K(objA022, "null cannot be cast to non-null type kotlin.Number");
                userFlowLogger2.flowEndCancel(userFlowLogger2.generateFlowId(iIntValue3, ((Number) objA022).intValue()), (String) c44871L9k.A00.get(2));
                return null;
            case 20062:
                UserFlowLogger userFlowLogger3 = (UserFlowLogger) C272118f.A01(65687);
                Object objA023 = c44871L9k.A02(0);
                C24750yX.A0K(objA023, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue4 = ((Number) objA023).intValue();
                Object objA024 = c44871L9k.A02(1);
                C24750yX.A0K(objA024, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue5 = ((Number) objA024).intValue();
                List list = c44871L9k.A00;
                userFlowLogger3.flowEndFail(userFlowLogger3.generateFlowId(iIntValue4, iIntValue5), (String) list.get(2), (String) list.get(3));
                return null;
            case 20065:
                UserFlowLogger userFlowLogger4 = (UserFlowLogger) C272118f.A01(65687);
                Object objA025 = c44871L9k.A02(0);
                C24750yX.A0K(objA025, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue6 = ((Number) objA025).intValue();
                Object objA026 = c44871L9k.A02(1);
                C24750yX.A0K(objA026, "null cannot be cast to non-null type kotlin.Number");
                userFlowLogger4.flowEndSuccess(userFlowLogger4.generateFlowId(iIntValue6, ((Number) objA026).intValue()));
                return null;
            case 20068:
                UserFlowLogger userFlowLogger5 = (UserFlowLogger) C272118f.A01(65687);
                Object objA027 = c44871L9k.A02(0);
                C24750yX.A0K(objA027, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue7 = ((Number) objA027).intValue();
                Object objA028 = c44871L9k.A02(1);
                C24750yX.A0K(objA028, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue8 = ((Number) objA028).intValue();
                List list2 = c44871L9k.A00;
                userFlowLogger5.flowMarkError(userFlowLogger5.generateFlowId(iIntValue7, iIntValue8), (String) list2.get(2), (String) list2.get(3));
                return null;
            case 20071:
                UserFlowLogger userFlowLogger6 = (UserFlowLogger) C272118f.A01(65687);
                Object objA002 = c44871L9k.A00();
                C24750yX.A0K(objA002, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue9 = ((Number) objA002).intValue();
                Object objA012 = c44871L9k.A01();
                C24750yX.A0K(objA012, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue10 = ((Number) objA012).intValue();
                List list3 = c44871L9k.A00;
                String str2 = (String) list3.get(2);
                Map mapA022 = C07260Aa.A02(list3.get(3));
                long jGenerateFlowId2 = userFlowLogger6.generateFlowId(iIntValue9, iIntValue10);
                if (mapA022 == null) {
                    userFlowLogger6.flowMarkPoint(jGenerateFlowId2, str2);
                    return null;
                }
                PointEditor pointEditorMarkPointWithEditor = userFlowLogger6.markPointWithEditor(jGenerateFlowId2, str2);
                Iterator itA122 = AnonymousClass001.A12(mapA022);
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    Object value3 = entryA132.getValue();
                    if (value3 instanceof Number) {
                        pointEditorMarkPointWithEditor.addPointData(AnonymousClass001.A0j(entryA132), AnonymousClass001.A01(entryA132.getValue()));
                    } else {
                        boolean z3 = value3 instanceof Boolean;
                        String strA0j2 = AnonymousClass001.A0j(entryA132);
                        Object value4 = entryA132.getValue();
                        if (z3) {
                            pointEditorMarkPointWithEditor.addPointData(strA0j2, AnonymousClass001.A1U(value4));
                        } else {
                            pointEditorMarkPointWithEditor.addPointData(strA0j2, LDT.A00(value4));
                        }
                    }
                }
                pointEditorMarkPointWithEditor.markerEditingCompleted();
                return null;
            case 20074:
                UserFlowLogger userFlowLogger7 = (UserFlowLogger) C272118f.A01(65687);
                Object objA029 = c44871L9k.A02(0);
                C24750yX.A0K(objA029, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue11 = ((Number) objA029).intValue();
                Object objA0210 = c44871L9k.A02(1);
                C24750yX.A0K(objA0210, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue12 = ((Number) objA0210).intValue();
                HTZ htz = (HTZ) c44871L9k.A00.get(2);
                boolean zEquals = "cancel".equals(htz.getString(35));
                String string3 = htz.getString(36);
                if (string3 == null) {
                    string3 = "IgBloks";
                }
                long j = htz.getInt(38, -1);
                UserFlowConfig userFlowConfig = new UserFlowConfig(string3, zEquals);
                userFlowConfig.mTtlMs = j;
                userFlowLogger7.flowStart(userFlowLogger7.generateFlowId(iIntValue11, iIntValue12), userFlowConfig);
                return null;
            case 20086:
                Object obj2 = c44871L9k.A00.get(0);
                C46774MPg c46774MPg = new C46774MPg();
                c46774MPg.A00 = obj2;
                return c46774MPg;
            case 20106:
                AbstractC36523HXa abstractC36523HXaA01 = AbstractC44953LDy.A01(c36624HaZ);
                C273418w c273418wA00 = C273318u.A00(67102);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(abstractC36523HXaA01.A00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                Map mapA0D = C05A.A0D(new C03R("THIRD_PARTY_COWATCH", C50376OPm.A00), new C03R("GROUP_EFFECTS", new C190528y9(c273418wA00, 30)), new C03R("COPLAY", new C190528y9(AbstractC29061Hl.A02(C1BN.A06(interfaceC90234Iy), 67894), 31)));
                Object objA06 = AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 68177);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = mapA0D.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entryA133 = AnonymousClass001.A13(it);
                    if (AbstractC165627oS.A1Z(objA06, (Function1) entryA133.getValue())) {
                        AbstractC93754aD.A1Q(entryA133, linkedHashMap);
                    }
                }
                return linkedHashMap.keySet();
            case 20108:
                AbstractC44953LDy.A01(c36624HaZ);
                Object obj3 = c44871L9k.A00.get(0);
                C24750yX.A0C(obj3);
                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 68165);
                if (!obj3.equals("discover.screenshare")) {
                    return null;
                }
                interfaceC22289Aj9.DAQ(5);
                return null;
            case 20117:
                HTZ htz2 = (HTZ) c44871L9k.A00();
                if (htz2 != null && (strA0E = htz2.A0E()) != null) {
                    String strA0H = htz2.A0H();
                    InterfaceC44543KyP interfaceC44543KyPA0A = htz2.A0A();
                    long j2 = htz2.getLong(40, -1L);
                    Long lValueOf = Long.valueOf(j2);
                    if (j2 < 0) {
                        lValueOf = null;
                    }
                    C118825ig c118825ig = c36624HaZ.A03;
                    if (c118825ig != null) {
                        C8QA c8qa = (C8QA) AbstractC29061Hl.A06(AbstractC165637oT.A0G(c118825ig.A00), 67469);
                        L73 l73 = interfaceC44543KyPA0A == null ? null : new L73(31, interfaceC44543KyPA0A, c36624HaZ);
                        Iterator it2 = c8qa.A0E.iterator();
                        while (it2.hasNext()) {
                            ((AbstractC201719hh) it2.next()).A02(lValueOf, strA0E, strA0H, l73);
                        }
                    }
                }
                return null;
            case 20121:
                C273418w c273418wA01 = C273318u.A01(AbstractC44953LDy.A01(c36624HaZ).A00, 82478);
                List list4 = c44871L9k.A00;
                Object obj4 = list4.get(0);
                C24750yX.A0C(obj4);
                String str3 = (String) obj4;
                Object obj5 = list4.get(1);
                C24750yX.A0C(obj5);
                HTZ htz3 = (HTZ) obj5;
                C06D.A04(htz3.A05 == 15968);
                C118825ig c118825ig2 = c36624HaZ.A03;
                C24750yX.A0K(c118825ig2, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                C24750yX.A0C(c118825ig2.A00);
                String string4 = htz3.getString(50);
                if (!C24750yX.areEqual(htz3.getString(44), "ig") || (string = htz3.getString(49)) == null || (string2 = htz3.getString(56)) == null) {
                    return null;
                }
                C26176CWc c26176CWc = (C26176CWc) C273418w.A0D(c273418wA01);
                FbUserSession fbUserSessionA00 = AbstractC44953LDy.A00(c36624HaZ);
                if (string4 == null) {
                    string4 = "";
                }
                if (string2.equals("IMAGE")) {
                    num = C0RG.A00;
                } else if (string2.equals("VIDEO")) {
                    num = C0RG.A01;
                } else if (string2.equals("IGTV")) {
                    num = C0RG.A0C;
                } else if (string2.equals("CAROUSEL")) {
                    num = C0RG.A0N;
                } else {
                    if (!string2.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                        throw AnonymousClass001.A0L(string2);
                    }
                    num = C0RG.A0Y;
                }
                c26176CWc.A00(fbUserSessionA00, num, string4, null, str3, string, string, string, "", "", "", 1, 1, htz3.getInt(38, 0));
                return null;
            case 20124:
                return A1U(c36624HaZ, c44871L9k);
            case 20129:
                Object obj6 = c44871L9k.A00.get(0);
                C24750yX.A0C(obj6);
                AbstractC44953LDy.A01(c36624HaZ);
                C8JB c8jb = (C8JB) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 66075);
                InterfaceC22289Aj9 interfaceC22289Aj92 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 68165);
                String string5 = ((HTZ) obj6).getString(35);
                if (string5 != null) {
                    switch (string5.hashCode()) {
                        case -1057364510:
                            str = "IG_LIKED_TAB";
                            if (string5.equals(str)) {
                                interfaceC22289Aj92.DAQ(7);
                                return null;
                            }
                            break;
                        case -709618756:
                            str = "IG_SAVED_TAB";
                            if (string5.equals(str)) {
                            }
                            break;
                        case -3894652:
                            if (string5.equals("AR_TRAY")) {
                                c8jb.A0I(C8JC.A06);
                                c8jb.A0J(C8I3.MULTIPEER);
                                return null;
                            }
                            break;
                        case 2007728856:
                            str = "IG_SUGGESTED_TAB";
                            if (string5.equals(str)) {
                            }
                            break;
                    }
                }
                return null;
            case 20130:
                Object obj7 = c44871L9k.A00.get(0);
                C24750yX.A0C(obj7);
                String str4 = (String) obj7;
                C118825ig c118825ig3 = c36624HaZ.A03;
                Context context2 = (c118825ig3 == null && (c118825ig3 = (C118825ig) c36624HaZ.A0C.get()) == null) ? null : c118825ig3.A00;
                if (context2 != null) {
                    A14 a14 = (A14) AbstractC272018e.A07(context2, 69423);
                    C8HU c8hu = (C8HU) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 66018);
                    C8HY c8hy = (C8HY) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 67687);
                    EffectItem effectItemA04 = c8hu.A04(str4);
                    if (effectItemA04 != null) {
                        AbstractC203109kD.A00(context2, c8hy, c8hu, effectItemA04);
                        return null;
                    }
                    if (str4.length() > 0) {
                        A14.A00(AbstractC93764aE.A08(context2), new C21145AAb(context2, c8hy, c8hu), a14, null, str4, null, false);
                        return null;
                    }
                }
                return null;
            case 20135:
                return A1a(c36624HaZ, c44871L9k);
            case 20136:
                AbstractC44953LDy.A01(c36624HaZ);
                Object objA0211 = c44871L9k.A02(0);
                C24750yX.A0K(objA0211, "null cannot be cast to non-null type kotlin.Number");
                int iIntValue13 = ((Number) objA0211).intValue();
                String str5 = (String) c44871L9k.A00.get(1);
                Object objA0212 = c44871L9k.A02(2);
                C24750yX.A0K(objA0212, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                List list5 = (List) objA0212;
                Object objA0213 = c44871L9k.A02(3);
                C24750yX.A0K(objA0213, "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext");
                C8BA c8ba = (C8BA) AbstractC29061Hl.A06(AbstractC44953LDy.A00(c36624HaZ), 66127);
                C24750yX.A0C(((C118825ig) objA0213).A00);
                C24750yX.A0G(list5, 2);
                if (str5 == null) {
                    c78353kW = C78343kV.A03;
                    strA0V = "Not handling response because thread_id is null";
                } else if (!str5.equals(c8ba.A01)) {
                    c78353kW = C78343kV.A03;
                    strA0V = "Not handling response because of thread_id mismatch";
                } else {
                    if (iIntValue13 == 2) {
                        boolean zIsEmpty = list5.isEmpty();
                        c78353kW = C78343kV.A03;
                        if (zIsEmpty) {
                            c78353kW.A09("JoinerTransparencyController", "Handling response, but no users to acknowledge", new Object[0]);
                        } else {
                            c78353kW.A05("JoinerTransparencyController", "Handling response, acknowledging users", new Object[0]);
                            ((C1915490r) C273418w.A0D(c8ba.A03)).A01(list5);
                        }
                        C48147Mug c48147Mug = c8ba.A00;
                        if (c48147Mug != null) {
                            settableFuture = c48147Mug.A04;
                            listenableFutureA03 = AnonymousClass463.A03(c48147Mug.A00, c48147Mug.A01, c48147Mug.A02, c48147Mug.A03);
                            settableFuture.setFuture(listenableFutureA03);
                        }
                        c78353kW.A05("JoinerTransparencyController", "Resetting controller state", new Object[0]);
                        c8ba.A01 = null;
                        c8ba.A00 = null;
                        return null;
                    }
                    c78353kW = C78343kV.A03;
                    strA0V = AbstractC10760Rg.A0V("Handling response, not starting call because suppression type is ", iIntValue13);
                }
                c78353kW.A05("JoinerTransparencyController", strA0V, new Object[0]);
                C48147Mug c48147Mug2 = c8ba.A00;
                if (c48147Mug2 != null) {
                    settableFuture = c48147Mug2.A04;
                    listenableFutureA03 = new C1FJ(new CallStartOutcome(C8BI.A02, "UserAborted"));
                    settableFuture.setFuture(listenableFutureA03);
                }
                c78353kW.A05("JoinerTransparencyController", "Resetting controller state", new Object[0]);
                c8ba.A01 = null;
                c8ba.A00 = null;
                return null;
            case 20140:
                C118825ig c118825ig4 = c36624HaZ.A03;
                if (c118825ig4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                HTZ htzA0G = A0G(c44871L9k, 0);
                Integer num2 = (Integer) c118825ig4.A01.get(R.id._name_removed__res_0x7f0b025b);
                C24750yX.A0G(htzA0G, 0);
                if (!C24750yX.areEqual(htzA0G.A0E(), "pop")) {
                    z = C24750yX.areEqual(htzA0G.A0E(), AbstractC36434HSp.A00(385));
                }
                K3P k3p = new K3P(Boolean.valueOf(htzA0G.getBoolean(36, false)), htzA0G.A0H(), new HT6(htzA0G, 0), z);
                C36687Hba c36687Hba = C36687Hba.A03;
                Context context3 = c118825ig4.A00;
                if (context3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c36687Hba.A05(context3, new C41737Jmi(false, true), k3p, c118825ig4, num2);
                return null;
            case 20143:
                C118825ig c118825ig5 = c36624HaZ.A03;
                if (c118825ig5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Context context4 = c118825ig5.A00;
                if (context4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Object objA003 = c44871L9k.A00();
                C24750yX.A0K(objA003, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz4 = (HTZ) objA003;
                Object objA0214 = c44871L9k.A02(1);
                C24750yX.A0K(objA0214, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz5 = (HTZ) objA0214;
                Object objA0215 = c44871L9k.A02(2);
                C24750yX.A0K(objA0215, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zA1U = AnonymousClass001.A1U(objA0215);
                Object objA013 = HTZ.A01(htz4, 38);
                C24750yX.A0K(objA013, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                Map map2 = (Map) objA013;
                InterfaceC44543KyP interfaceC44543KyPAnO = htz4.AnO(40);
                if (interfaceC44543KyPAnO != null) {
                    Object objA004 = AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyPAnO);
                    C24750yX.A0K(objA004, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                    map = (Map) objA004;
                } else {
                    map = null;
                }
                int i2 = htz5.A05;
                InterfaceC50500OVr interfaceC50500OVrA00 = (i2 == 16542 || i2 == 16690 || i2 == 16700 || i2 == 16737 || i2 == 16790) ? AbstractC33121bL.A00(htz5, i2) : null;
                HTZ htzB0l = htz4.B0l(51);
                C36687Hba.A03.A05(context4, new C41737Jmi(false, true), new K3R(new C48951Ndv(interfaceC50500OVrA00, AbstractC48479N6w.A00(context4, htzB0l != null ? Integer.valueOf(htzB0l.A05) : interfaceC50500OVrA00 != null ? interfaceC50500OVrA00.B6n() : null), Boolean.valueOf(htz4.getBoolean(43, true)), htz4.A0I(), map2, map), c118825ig5, c36624HaZ, htz5, htz4, zA1U), c118825ig5, Integer.valueOf(i2));
                return null;
            case 20169:
                return ((LGI) AbstractC44953LDy.A01(c36624HaZ).A03.A00.get()).A00;
            case 20171:
                Object objA0216 = c44871L9k.A02(0);
                C24750yX.A0K(objA0216, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) objA0216;
                C118825ig c118825ig6 = c36624HaZ.A03;
                if (c118825ig6 != null && (context = c118825ig6.A00) != null) {
                    try {
                        Uri uriA04 = C0C4.A04(str6);
                        if (uriA04 != null) {
                            Intent intentA0C = AbstractC93734aB.A0C();
                            intentA0C.setData(uriA04);
                            intentA0C.setPackage("com.android.vending");
                            AbstractC44811L6q.A0M().A0B(context, intentA0C);
                            return null;
                        }
                    } catch (SecurityException unused) {
                    }
                }
                return null;
            case 20173:
                return Boolean.valueOf(AbstractC36841HeB.A01(c44871L9k.A02(0)));
            case 20175:
                Context context5 = AbstractC44953LDy.A01(c36624HaZ).A00;
                Object objA0217 = c44871L9k.A02(0);
                C24750yX.A0K(objA0217, "null cannot be cast to non-null type kotlin.String");
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", (String) objA0217);
                intent.setType("text/plain");
                AbstractC10200Or.A0B(context5, Intent.createChooser(intent, null));
                return null;
            case 20198:
                Object objA0218 = c44871L9k.A02(0);
                C24750yX.A0K(objA0218, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                HTZ htz6 = (HTZ) objA0218;
                Object objA0219 = c44871L9k.A02(1);
                C24750yX.A0K(objA0219, "null cannot be cast to non-null type kotlin.Number");
                float fFloatValue = ((Number) objA0219).floatValue();
                C118825ig c118825ig7 = c36624HaZ.A03;
                if (c118825ig7 == null) {
                    throw AnonymousClass001.A0O();
                }
                Object objA062 = HYL.A06(htz6, c118825ig7);
                if (objA062 instanceof C40240J6d) {
                    C2IO.A02(null);
                    SeekBar seekBar = ((C40240J6d) objA062).A0D;
                    if (seekBar != null) {
                        seekBar.setProgress((int) (fFloatValue * 2.1474836E9f));
                        return null;
                    }
                }
                return null;
            case 20231:
                return ((NFL) C273318u.A05(AbstractC44953LDy.A01(c36624HaZ).A00, 131544)).A02((String) c44871L9k.A00.get(0));
            case 20233:
                Object objA0220 = c44871L9k.A02(0);
                C24750yX.A0K(objA0220, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                return JGC.A00((HTZ) objA0220);
            case 20240:
                try {
                    LEG leg = LEG.A00;
                    Object objA005 = c44871L9k.A00();
                    C24750yX.A0K(objA005, "null cannot be cast to non-null type kotlin.String");
                    return leg.A03(new JSONObject((String) objA005));
                } catch (JSONException e) {
                    throw new IllegalArgumentException("Trying to decode malformed json", e);
                }
            case 20241:
                try {
                    LEG leg2 = LEG.A00;
                    Object objA006 = c44871L9k.A00();
                    C24750yX.A0K(objA006, "null cannot be cast to non-null type kotlin.String");
                    return leg2.A02(new JSONArray((String) objA006));
                } catch (JSONException e2) {
                    throw new IllegalArgumentException("Trying to decode malformed json", e2);
                }
            case 20242:
                return LEG.A00.A01(c44871L9k.A00.get(0), false, true);
            case 20243:
                LEG leg3 = LEG.A00;
                List list6 = c44871L9k.A00;
                return leg3.A01(list6.get(0), AbstractC36841HeB.A01(list6.get(1)), true);
            case 20244:
                LEG leg4 = LEG.A00;
                List list7 = c44871L9k.A00;
                return leg4.A01(list7.get(0), AbstractC36841HeB.A01(list7.get(1)), false);
            case 20247:
                String str7 = (String) c44871L9k.A02(0);
                String str8 = (String) c44871L9k.A02(1);
                C24750yX.A0G(str7, 0);
                C24750yX.A0G(str8, 1);
                return Boolean.valueOf(StringRegexUtils.matchesRegex(str7, str8));
            case 20249:
                Object objA0221 = c44871L9k.A02(0);
                C24750yX.A0K(objA0221, "null cannot be cast to non-null type kotlin.String");
                Uri uriA042 = C0C4.A04((String) objA0221);
                C24750yX.A0C(uriA042);
                String host = uriA042.getHost();
                String path = uriA042.getPath();
                Set<String> queryParameterNames = uriA042.getQueryParameterNames();
                HashMap map3 = new HashMap();
                if (host != null) {
                    map3.put(ConstantsKt.DEVICE_ID_HOST, host);
                }
                if (path != null) {
                    map3.put("path", path);
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                Iterator<String> it3 = queryParameterNames.iterator();
                while (it3.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it3);
                    String queryParameter = uriA042.getQueryParameter(strA0h);
                    if (queryParameter != null) {
                        mapA0w.put(strA0h, queryParameter);
                    }
                }
                map3.put("url_params", mapA0w);
                return map3;
            case 20261:
                Object objA0222 = c44871L9k.A02(0);
                C24750yX.A0K(objA0222, "null cannot be cast to non-null type kotlin.String");
                return AbstractC18130li.A0A((String) objA0222).toString();
            case 20278:
                return A0C(c36624HaZ, c44871L9k);
            case 20286:
                Object objA0223 = c44871L9k.A02(0);
                C24750yX.A0K(objA0223, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                Object objA0224 = c44871L9k.A02(1);
                C24750yX.A0K(objA0224, "null cannot be cast to non-null type kotlin.String");
                String str9 = (String) objA0224;
                C36894Hf4 c36894Hf4 = (C36894Hf4) HYL.A06((HTZ) objA0223, A0A(c36624HaZ, c44871L9k, 2));
                if (c36894Hf4 == null) {
                    return null;
                }
                C24750yX.A0G(str9, 0);
                String strA0e2 = null;
                C2IO.A02(null);
                TextInputView textInputView = c36894Hf4.A02;
                CharSequence charSequence = c36894Hf4.A04;
                if (textInputView != null) {
                    if (charSequence != null && (strA0e = AnonymousClass001.A0e(str9, AbstractC44811L6q.A0o(charSequence))) != null) {
                        str9 = strA0e;
                    }
                    TextInputView textInputView2 = c36894Hf4.A02;
                    if (textInputView2 != null) {
                        textInputView2.append(str9);
                    }
                } else if (charSequence == null || (strA0e2 = AnonymousClass001.A0e(str9, AbstractC44811L6q.A0o(charSequence))) == null) {
                    strA0e2 = str9;
                }
                c36894Hf4.A04 = strA0e2;
                return null;
            default:
                return A1g(c36624HaZ, c44871L9k, i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object A2E(C44871L9k c44871L9k, Object obj, Object obj2) {
        String strA00;
        Fragment fragment = ((LD7) obj2).A01;
        fragment.requireActivity();
        C273418w c273418wA00 = C273318u.A00(135);
        C273418w c273418wA002 = C273318u.A00(115547);
        Object objA02 = c44871L9k.A02(0);
        HTZ htz = (HTZ) c44871L9k.A02(1);
        String strA0G = htz.A0G();
        if (strA0G != null && !strA0G.isEmpty()) {
            switch (strA0G.hashCode()) {
                case -1367751899:
                    if (strA0G.equals("camera")) {
                        strA00 = "android.permission.CAMERA";
                        break;
                    }
                    break;
                case -196315310:
                    if (strA0G.equals("gallery")) {
                        if (Build.VERSION.SDK_INT < 33) {
                            strA00 = AnonymousClass000.A00(113);
                            break;
                        } else {
                            strA00 = AbstractC93724aA.A00(5);
                            break;
                        }
                    }
                    break;
                case -94789412:
                    if (strA0G.equals("read_contacts")) {
                        strA00 = "android.permission.READ_CONTACTS";
                        break;
                    }
                    break;
            }
            ((C186188pa) C273418w.A0D(c273418wA00)).A0C(fragment.requireActivity()).AHf(new M0m(0, c273418wA002, htz.A0B(), obj, objA02), new String[]{strA00});
            return null;
        }
        return null;
    }

    public static Object A2F(C44871L9k c44871L9k, String str, String str2, List list) throws MLQ {
        try {
            Locale locale = new Locale(str2, "");
            String[] strArrA1b = C18N.A1b(list, 0);
            Object[] objArrCopyOf = Arrays.copyOf(strArrA1b, strArrA1b.length);
            return C18N.A0x(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        } catch (Exception e) {
            Object objA02 = c44871L9k.A02(0);
            C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
            String strA2O = A2O(c44871L9k, 3);
            String strA14 = AbstractC10760Rg.A14("Error when evaluating ", A2O(c44871L9k, 4), " fbt {", strA2O, "} (", (String) objA02, ')');
            C24750yX.A0G(strA14, 1);
            throw new MLQ(strA14, e);
        }
    }

    public static Object A2G(InterfaceC44543KyP interfaceC44543KyP, C36624HaZ c36624HaZ, Object obj, InterfaceC44543KyP interfaceC44543KyP2, CharSequence charSequence, C118825ig c118825ig) {
        Map map;
        C78023jr c78023jr;
        Double dA0j;
        Long lA0g;
        if (c118825ig.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        C271918d c271918dA00 = C271918d.A00(131599);
        List listA0x = AbstractC93744aC.A0x(charSequence, ":", 2);
        if (listA0x.size() == 2) {
            Object obj2 = listA0x.get(0);
            Object obj3 = listA0x.get(1);
            C48691NKs c48691NKs = (C48691NKs) c271918dA00.get();
            C24750yX.A0G(obj2, 0);
            C24750yX.A0G(obj3, 1);
            Map map2 = (Map) C48691NKs.A05.get();
            if (map2 != null && (map = (Map) map2.get(obj2)) != null && (c78023jr = (C78023jr) map.get(obj3)) != null) {
                long jA00 = c78023jr.A00();
                if ((obj instanceof Boolean) && c78023jr.A06 == 1) {
                    C70473Ld c70473Ld = (C70473Ld) C273418w.A0D(c48691NKs.A04);
                    boolean zA1U = AnonymousClass001.A1U(obj);
                    InterfaceC09560Li interfaceC09560Li = c70473Ld.A00;
                    if (interfaceC09560Li != null) {
                        interfaceC09560Li.updateOverrideForParam(jA00, zA1U);
                    }
                } else {
                    boolean z = obj instanceof String;
                    if (z && c78023jr.A06 == 3) {
                        String str = (String) obj;
                        InterfaceC09560Li interfaceC09560Li2 = ((C70473Ld) C273418w.A0D(c48691NKs.A04)).A00;
                        if (interfaceC09560Li2 != null) {
                            interfaceC09560Li2.updateOverrideForParam(jA00, str);
                        }
                    } else {
                        int i = c78023jr.A06;
                        if (i == 2) {
                            if (obj instanceof Number) {
                                lA0g = AbstractC93744aC.A0Y((Number) obj);
                            } else if (z) {
                                lA0g = AbstractC18180ln.A0g((String) obj);
                            }
                            if (lA0g != null) {
                                long jLongValue = lA0g.longValue();
                                InterfaceC09560Li interfaceC09560Li3 = ((C70473Ld) C273418w.A0D(c48691NKs.A04)).A00;
                                if (interfaceC09560Li3 != null) {
                                    interfaceC09560Li3.updateOverrideForParam(jA00, jLongValue);
                                }
                            }
                        } else if (i == 4) {
                            if (obj instanceof Number) {
                                dA0j = Double.valueOf(((Number) obj).doubleValue());
                            } else if (z) {
                                dA0j = AbstractC18190lo.A0j((String) obj);
                            }
                            if (dA0j != null) {
                                double dDoubleValue = dA0j.doubleValue();
                                InterfaceC09560Li interfaceC09560Li4 = ((C70473Ld) C273418w.A0D(c48691NKs.A04)).A00;
                                if (interfaceC09560Li4 != null) {
                                    interfaceC09560Li4.updateOverrideForParam(jA00, dDoubleValue);
                                }
                            }
                        }
                    }
                }
                ((MobileConfigCxxChangeListener) C273418w.A0D(c48691NKs.A00)).onConfigChanged(new String[]{(String) obj2});
                AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP);
                C00B.A00("Messenger Android logout internal settings override mobile config restart");
                return null;
            }
        }
        AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP2);
        return null;
    }

    public static Object A2H(Object obj, List list, long j, Context context, Object obj2, Object obj3) {
        Object obj4 = list.get(2);
        Number number = obj4 == null ? null : (Number) obj4;
        Calendar calendar = Calendar.getInstance();
        if (number != null) {
            calendar.setTimeInMillis(number.longValue() * 1000);
        }
        Object obj5 = list.get(4);
        if (obj5 != null) {
            calendar.setTimeZone(TimeZone.getTimeZone((String) obj5));
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(context, new DBL(1, obj, calendar, obj2, obj3), calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialog.getDatePicker().setMinDate(j * 1000);
        datePickerDialog.show();
        return null;
    }

    public static Object A2I(String str, String str2, int i, C118825ig c118825ig) {
        EnumC124815uB enumC124815uB;
        FbUserSession fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig);
        AbstractC272018e.A05(131108);
        String strValueOf = String.valueOf(i);
        boolean zA0Q = C24750yX.A0Q(0, fbUserSessionA00, strValueOf);
        C121225nQ c121225nQ = new C121225nQ(fbUserSessionA00, strValueOf);
        C24750yX.A0G(str2, 0);
        C24750yX.A0G(str, zA0Q ? 1 : 0);
        int iHashCode = str.hashCode();
        if (iHashCode != -817598092) {
            if (iHashCode != -314765822) {
                if (iHashCode == 1671672458 && str.equals("dismiss")) {
                    enumC124815uB = EnumC124815uB.A03;
                    c121225nQ.A02(enumC124815uB, str2);
                    AbstractC29061Hl.A06(fbUserSessionA00, 148107);
                }
            } else if (str.equals("primary")) {
                enumC124815uB = EnumC124815uB.A05;
                c121225nQ.A02(enumC124815uB, str2);
                AbstractC29061Hl.A06(fbUserSessionA00, 148107);
            }
        } else if (str.equals("secondary")) {
            enumC124815uB = EnumC124815uB.A06;
            c121225nQ.A02(enumC124815uB, str2);
            AbstractC29061Hl.A06(fbUserSessionA00, 148107);
        }
        return null;
    }

    public static Object A2J(String str, List list, Map map, List list2, String str2, String str3, Boolean bool, String str4, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, C36624HaZ c36624HaZ, C118825ig c118825ig) {
        Context context;
        Boolean bool2;
        C49857O1j c49857O1j;
        String str5 = "VERIFY_FACTOR";
        if (str4.equals("VERIFY_FACTOR") && (str3.equals("SMS_OTP") || str3.equals("MFT_SMS_OTP") || str3.equals("MFT_RECOVERY_CODE"))) {
            C24750yX.A0F(c118825ig);
            context = c118825ig.A00;
            c49857O1j = new C49857O1j(c36624HaZ, interfaceC44543KyP2, interfaceC44543KyP, 0);
            String strA0c = AnonymousClass001.A0c("need_register_trusted_device_key", map);
            if (strA0c != null && !strA0c.equalsIgnoreCase("false")) {
                HashMap mapA0w = AnonymousClass001.A0w();
                C49859O1l c49859O1l = new C49859O1l(context, c49857O1j, str2, str, list2, list, map);
                NOo nOoA00 = BlueFBPayGatingProvider.A00(context);
                String strValueOf = mapA0w.get("target_account_id") != null ? String.valueOf(mapA0w.get("target_account_id")) : null;
                C48643NDz c48643NDzA00 = AbstractC48712NMi.A00("MFT_TRUSTED_DEVICE", AnonymousClass001.A0t());
                mapA0w.put(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY, c48643NDzA00.A08);
                mapA0w.put("device_id", BlueDeviceInfoProvider.A00(context).A00());
                mapA0w.put("app_id", context.getPackageName());
                mapA0w.put("auth_ticket_type", c48643NDzA00.A04);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                hashSetA0x.add(c48643NDzA00);
                C46905MVr c46905MVrA01 = AbstractC48712NMi.A01("CREATE_AUTH_TICKET_BASED_FACTOR", "MFT_TRUSTED_DEVICE", str2, str, strValueOf, hashSetA0x, AnonymousClass001.A0t(), mapA0w);
                AbstractC48712NMi.A03(nOoA00, new C49858O1k(context, c49859O1l, c46905MVrA01, str2, str, 0), c46905MVrA01);
                return null;
            }
            bool2 = false;
        } else {
            C24750yX.A0F(c118825ig);
            context = c118825ig.A00;
            bool2 = bool;
            c49857O1j = new C49857O1j(c36624HaZ, interfaceC44543KyP2, interfaceC44543KyP, 1);
            str5 = str4;
        }
        AbstractC48712NMi.A02(context, c49857O1j, bool2, str3, str5, str2, str, list2, list, map);
        return null;
    }

    @NeverInline
    public static Object A2K(List list, int i) {
        Object obj = list.get(i);
        C24750yX.A0C(obj);
        return obj;
    }

    public static final String A2L(L9S l9s, String str) throws IOException {
        File fileA08 = l9s.A08(C0RG.A00, AbstractC10760Rg.A0Z("SCP_", str), ".jpg");
        if (fileA08 == null) {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("File from TempFileManager null");
            AbstractC93754aD.A1H(C18P.A0X(), "temp_file_not_created", illegalStateExceptionA0P, 33888356);
            throw illegalStateExceptionA0P;
        }
        try {
            String canonicalPath = fileA08.getCanonicalPath();
            C24750yX.A0F(canonicalPath);
            return canonicalPath;
        } catch (IOException e) {
            AbstractC93754aD.A1H(C18P.A0X(), "temp_file_not_created", e, 33888356);
            throw new IllegalStateException(e);
        }
    }

    public static String A2M(HTZ htz, String str) {
        String string = htz.getString(36);
        return string != null ? string : str;
    }

    @NeverInline
    public static String A2N(C44871L9k c44871L9k) {
        Object objA00 = c44871L9k.A00();
        C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.String");
        return (String) objA00;
    }

    public static String A2O(C44871L9k c44871L9k, int i) {
        Object objA02 = c44871L9k.A02(i);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        return (String) objA02;
    }

    @NeverInline
    public static String A2P(C44871L9k c44871L9k, int i) {
        Object objA02 = c44871L9k.A02(i);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        return (String) objA02;
    }

    public static String A2Q(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "url_safe";
            case 2:
                return "no_padding";
            case 3:
                return "no_wrap";
            default:
                return "default";
        }
    }

    public static final String A2R(Object obj) {
        ArrayList arrayListA1R;
        String str;
        String str2;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            arrayListA1R = ECH.A11(map);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                arrayListA1R.add(AbstractC10760Rg.A0b(A2R(entryA13.getKey()), A2R(entryA13.getValue()), '='));
            }
            str = "{ ";
            str2 = " }";
        } else {
            if (!(obj instanceof List)) {
                return obj instanceof String ? AbstractC10760Rg.A0O((String) obj, '\"', '\"') : String.valueOf(obj);
            }
            Iterable iterable = (Iterable) obj;
            arrayListA1R = AnonymousClass177.A1R(iterable);
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(A2R(it.next()));
            }
            str = "[ ";
            str2 = " ]";
        }
        return AbstractC12100Xa.A0b(", ", str, str2, arrayListA1R, null, -1);
    }

    public static final String A2S(String str) throws IOException {
        File fileA08 = AbstractC44814L6t.A0F().A08(C0RG.A00, "SCP_SELFIE_", str);
        String canonicalPath = null;
        if (fileA08 == null) {
            return null;
        }
        try {
            canonicalPath = fileA08.getCanonicalPath();
            return canonicalPath;
        } catch (IOException unused) {
            return canonicalPath;
        }
    }

    public static ArrayList A2T(HYP hyp, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HYD hyd = (HYD) it.next();
            if (!hyp.A0O) {
                C2IO.A02(AbstractC36434HSp.A00(16));
                hyp.A0J.add(hyd);
                HYP.A02(hyp);
            }
            arrayListA0t.add(hyd.A02);
        }
        return arrayListA0t;
    }

    @NeverInline
    public static Map A2U(C36624HaZ c36624HaZ, HTZ htz, int i) {
        if (htz == null || htz.AnO(i) == null) {
            return AnonymousClass001.A0w();
        }
        return (Map) AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, htz.AnO(i));
    }

    public static final C0Es A2V(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        List list = c44871L9k.A00;
        HTZ htz = (HTZ) list.get(0);
        Object obj = list.get(1);
        AbstractC44810L6p.A1J(obj);
        String str = (String) obj;
        Object obj2 = list.get(2);
        C118825ig c118825igA0A = A0A(c36624HaZ, c44871L9k, 3);
        int iA00 = AbstractC36527HXe.A00(str);
        if (iA00 < 32) {
            AbstractC36971HgL.A02("BKBloksActionComponentSetAttrImpl", String.format(AbstractC36434HSp.A00(207), Integer.valueOf(iA00), str, htz != null ? Integer.valueOf(htz.A05) : XplatRemoteAsset.UNKNOWN));
        }
        Object objA06 = HYL.A06(htz, c118825igA0A);
        if (objA06 == null || !(objA06 instanceof InterfaceC50489OVb) || !((InterfaceC50489OVb) objA06).CwK(c118825igA0A, obj2, iA00)) {
            HYP hypA04 = HYL.A04(c118825igA0A);
            long j = htz.A04;
            C39373Inu c39373Inu = new C39373Inu();
            c39373Inu.A00 = iA00;
            c39373Inu.A01 = obj2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            hypA04.A0E(new C36915HfP(j), c39373Inu);
        }
        return C0Es.A00;
    }

    public static final C0Es A2W(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw AnonymousClass001.A0O();
        }
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA01;
        String strA14 = AbstractC44812L6r.A14(c44871L9k, 2);
        List list = c44871L9k.A00;
        String strA0i = AbstractC44811L6q.A0i(list, 3);
        String strA0i2 = AbstractC44811L6q.A0i(list, 4);
        String strA0i3 = AbstractC44811L6q.A0i(list, 5);
        List list2 = (List) list.get(6);
        String strA142 = AbstractC44812L6r.A14(c44871L9k, 7);
        Object objA02 = c44871L9k.A02(8);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        Map map = (Map) objA02;
        Map map2 = (Map) list.get(9);
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 10);
        InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 11);
        HTZ htz = (HTZ) list.get(12);
        List listAwH = htz != null ? htz.AwH(40) : null;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        N0O n0oA0A = C95914eP.A0A();
        C24750yX.A0C(n0oA0A);
        O1O o1o = new O1O(c36624HaZ, interfaceC44543KyPA00, interfaceC44543KyPA002);
        C18O.A1M(str, 3, strA14);
        AbstractC93744aC.A1L(strA142, 9, map);
        C46983MZd c46983MZd = new C46983MZd();
        c46983MZd.A00 = context;
        c46983MZd.A02 = n0oA0A;
        c46983MZd.A07 = str;
        c46983MZd.A08 = strA14;
        c46983MZd.A03 = strA0i;
        c46983MZd.A04 = strA0i2;
        c46983MZd.A05 = strA0i3;
        c46983MZd.A0A = list2;
        c46983MZd.A06 = strA142;
        c46983MZd.A0B = map;
        c46983MZd.A0C = map2;
        c46983MZd.A01 = o1o;
        c46983MZd.A09 = listAwH;
        c46983MZd.A0D = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC47403MhY.A00(c46983MZd);
        return C0Es.A00;
    }

    public static void A2X() {
        C24750yX.A0K(null, "null cannot be cast to non-null type kotlin.Number");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static void A2Y(InterfaceC44628Kzm interfaceC44628Kzm, C118825ig c118825ig) {
        C36687Hba c36687Hba = C36687Hba.A03;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        c36687Hba.A04(context, new C41737Jmi(false, true), interfaceC44628Kzm, c118825ig);
    }

    public static void A2Z(InterfaceC44628Kzm interfaceC44628Kzm, C118825ig c118825ig) {
        C36687Hba c36687Hba = C36687Hba.A03;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        c36687Hba.A04(context, new C41737Jmi(false, true), interfaceC44628Kzm, c118825ig);
    }

    @NeverInline
    public static final void A2a(C118825ig c118825ig, List list) {
        if (AbstractC22359AkK.A1Y(c118825ig.A01.get(R.id._name_removed__res_0x7f0b023f))) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).setDuration(0L);
            }
        }
    }

    public static final void A2b(C36624HaZ c36624HaZ, C44871L9k c44871L9k, InterfaceC44543KyP interfaceC44543KyP, String str) {
        C24750yX.A0G(c44871L9k, 2);
        try {
            AbstractC36680HbT.A01(c36624HaZ, c44871L9k, interfaceC44543KyP, C0RG.A00);
        } catch (C43276Kc6 e) {
            AbstractC36971HgL.A00(null, "BKBloksActionBloksInflateImpl", AbstractC10760Rg.A0Z("Exception while executing ", str), e);
        }
    }

    public static final void A2c(Integer num, String str) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(str, 2);
        C09U c09uA00 = C09T.A00(new String[0]);
        if (c09uA00.hasNext()) {
            Object next = c09uA00.next();
            next.getClass();
            throw C18O.A0T("No implementation bound to key: %s", new Object[]{next});
        }
    }

    public static final boolean A2d() {
        return ValueAnimator.areAnimatorsEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0011  */
    @Override // p000X.InterfaceC44380Kvi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object ASD(C36624HaZ c36624HaZ, C44871L9k c44871L9k, UBH ubh) {
        boolean z;
        if (!(ubh instanceof C36683HbW)) {
            throw AnonymousClass002.A05(ubh, "Unsupported LispyInterpreterIdentifier: ", AnonymousClass001.A0k());
        }
        int i = ((C36683HbW) ubh).A00;
        if (i != 20322) {
            z = i == 20324;
        }
        if (!z) {
            try {
                if (AbstractC40851qU.A01.Bc3()) {
                    String strA00 = HY5.A01.A00(i);
                    if (strA00 == null) {
                        strA00 = String.valueOf(i);
                    }
                    AbstractC40851qU.A01(strA00);
                }
            } finally {
            }
        }
        return A1F(this, c36624HaZ, c44871L9k, i, z);
    }

    public LBM() {
        this(null);
    }
}
