package com.facebook.video.fbgrootplayer;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.AbstractC18990nK;
import p000X.AbstractC203909mB;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C131276Fw;
import p000X.C167207rt;
import p000X.C167227rv;
import p000X.C167327sI;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C4GG;
import p000X.C6I3;
import p000X.J2T;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes10.dex */
public final class FbGrootDebugDataModel {

    @JsonProperty("is_device_casting")
    public final boolean isDeviceCasting;

    @JsonProperty("is_from_dialog_open")
    public final boolean isFromDialogOpen;

    @JsonProperty("is_in_fullscreen")
    public final boolean isInFullscreen = false;

    @JsonProperty("is_in_groot_fullscreen")
    public final boolean isInGrootFullscreen = false;

    @JsonProperty("last_active_player_origin")
    public String lastActivePlayerOrigin;

    @JsonProperty("last_active_video_id")
    public String lastActiveVideoId;

    @JsonProperty("transition_nodes")
    public final ImmutableList<State> transitionNodes;

    @JsonProperty("video_states")
    public final ImmutableList<State> videoStates;

    @AutoGenJsonDeserializer
    public final class CoverImageState {

        @JsonProperty("visibility")
        public String visibility;
    }

    @AutoGenJsonDeserializer
    public final class LoadingSpinnerPluginState {

        @JsonProperty("visibility")
        public String visibility;
    }

    @AutoGenJsonDeserializer
    /* loaded from: classes5.dex */
    public final class Player {

        @JsonProperty("player_event_bus")
        public String eventBus;

        @JsonProperty("groot_player_id")
        public String grootPlayerId;

        @JsonProperty("hero_player_id")
        public String heroPlayerId;

        @JsonProperty("playback_state")
        public String playbackState;

        @JsonProperty("player_video_container")
        public String playerContainer;

        @JsonProperty("player_events")
        public List<PlayerEvent> playerEvents;

        @JsonProperty("player_force_texture_view_match_parent")
        public String playerForceTextureViewMatchParent;

        @JsonProperty("player_format")
        public String playerFormat;

        @JsonProperty("player_id")
        public String playerId;

        @JsonProperty("player_origin")
        public String playerOrigin;

        @JsonProperty("player_released")
        public String playerReleased;

        @JsonProperty("player_view_state")
        public String playerViewState;

        @JsonProperty("surface_id")
        public String surfaceId;

        @JsonProperty("surface_state")
        public String surfaceState;

        @JsonProperty(TraceFieldType.VideoId)
        public String videoId;
    }

    @AutoGenJsonDeserializer
    public final class PlayerErrorPluginState {

        @JsonProperty("can_retry")
        public boolean canRetry;

        @JsonProperty(TraceFieldType.ErrorCode)
        public int errorCode;

        @JsonProperty("error_message")
        public String errorMessage;

        @JsonProperty("visibility")
        public String visibility;

        @JsonProperty("visibility_count")
        public int visibilityCount;
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    /* loaded from: classes5.dex */
    public abstract class PlayerEvent {

        @JsonProperty("event")
        public String eventName;

        @JsonProperty("payload")
        public String payload;

        @JsonProperty(Property.SYMBOL_Z_ORDER_SOURCE)
        public String source;

        @JsonProperty("timestamp")
        public String timestamp;
    }

    @AutoGenJsonDeserializer
    public final class SoundToggleState {

        @JsonProperty("toggle_status")
        public String toggle_status;
    }

    @AutoGenJsonDeserializer
    public final class State {

        @JsonProperty("cover_image_state")
        public CoverImageState coverImageState;

        @JsonProperty("current_player")
        public Player currentPlayer;

        @JsonProperty("default_player")
        public Player defaultPlayer;

        @JsonProperty("event_bus")
        public String eventBus;

        @JsonProperty("loading_spinner_plugin_state")
        public LoadingSpinnerPluginState loadingSpinnerPluginState;

        @JsonProperty("player_error_plugin_state")
        public PlayerErrorPluginState playerErrorPlugin;

        @JsonProperty("sound_toggle_state")
        public SoundToggleState soundToggleState;

        @JsonProperty("state_id")
        public String stateId;

        @JsonProperty("state_player_format")
        public String statePlayerFormat;

        @JsonProperty("state_player_origin")
        public String statePlayerOrigin;

        @JsonProperty("transition_info")
        public TransitionInfo transitionInfo;

        @JsonProperty("tv_cast_plugin_state")
        public TVCastPluginState tvCastPluginState;

        @JsonProperty("video_container")
        public String videoContainer;

        @JsonProperty(TraceFieldType.VideoId)
        public String videoId;
    }

    @AutoGenJsonDeserializer
    public final class TVCastPluginState {

        @JsonProperty("casting_status")
        public String casting_status;
    }

    @AutoGenJsonDeserializer
    public final class TransitionInfo {

        @JsonProperty("destination_node_id")
        public String destinationNodeId;

        @JsonProperty("source_node_id")
        public String sourceNodeId;

        @JsonProperty("transition_state")
        public String transitionState;
    }

    public FbGrootDebugDataModel(C131276Fw c131276Fw) {
        String string;
        ImmutableList immutableListM410of;
        this.isDeviceCasting = c131276Fw.A0H.get();
        C167207rt c167207rt = (C167207rt) c131276Fw.A0I.get();
        if (c167207rt != null) {
            this.lastActiveVideoId = c167207rt.A01;
            string = c167207rt.A00.toString();
        } else {
            string = "";
            this.lastActiveVideoId = "";
        }
        this.lastActivePlayerOrigin = string;
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(c131276Fw.A0B());
        while (c4ggA0e.hasNext()) {
            C167227rv c167227rv = (C167227rv) c4ggA0e.next();
            C24750yX.A0F(c167227rv);
            builder.add((Object) A00(c167227rv));
        }
        LinkedList linkedList = c131276Fw.A0G;
        if (linkedList == null || linkedList.isEmpty()) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : linkedList) {
                if (obj instanceof C03R) {
                    arrayListA0t.add(obj);
                }
            }
            immutableListM410of = ImmutableList.copyOf((Collection) arrayListA0t);
        }
        C24750yX.A0F(immutableListM410of);
        C4GG c4ggA0e2 = C18N.A0e(immutableListM410of);
        while (c4ggA0e2.hasNext()) {
            builder2.add((Object) A00((C167227rv) ((C03R) c4ggA0e2.next()).second));
        }
        this.videoStates = builder.build();
        this.transitionNodes = builder2.build();
        this.isFromDialogOpen = false;
    }

    public static final State A00(C167227rv c167227rv) {
        String str;
        String str2;
        String strA00;
        String str3;
        C24750yX.A0G(c167227rv, 0);
        String strA16 = AbstractC165627oS.A16(c167227rv);
        VideoPlayerParams videoPlayerParams = c167227rv.A0I;
        String strA002 = StrictModeDI.empty;
        if (videoPlayerParams == null || (str = videoPlayerParams.A0u) == null) {
            str = StrictModeDI.empty;
        }
        String string = c167227rv.A0H.toString();
        C6I3 c6i3 = c167227rv.A0F;
        if (c6i3 == null || (str2 = c6i3.value) == null) {
            str2 = StrictModeDI.empty;
        }
        ImmutableMap immutableMapA08 = c167227rv.A08();
        if (c167227rv.A07() == null) {
            strA00 = StrictModeDI.empty;
        } else {
            strA00 = AbstractC18990nK.A00(c167227rv.A07());
            C24750yX.A0C(strA00);
        }
        if (c167227rv.A03() != null) {
            strA002 = AbstractC18990nK.A00(c167227rv.A03());
            C24750yX.A0C(strA002);
        }
        Player playerA00 = AbstractC203909mB.A00(c167227rv.A04());
        Player playerA002 = AbstractC203909mB.A00((C167327sI) c167227rv.A04.get());
        switch (c167227rv.A0U.intValue()) {
            case 1:
                str3 = "OPEN";
                break;
            case 2:
                str3 = "CLOSED";
                break;
            case 3:
                str3 = "RESET";
                break;
            default:
                str3 = "UNSET";
                break;
        }
        String strA003 = AbstractC18990nK.A00(c167227rv.A01);
        C24750yX.A0C(strA003);
        String strA004 = AbstractC18990nK.A00(c167227rv.A00);
        C24750yX.A0C(strA004);
        TransitionInfo transitionInfo = new TransitionInfo();
        transitionInfo.transitionState = str3;
        transitionInfo.sourceNodeId = strA003;
        transitionInfo.destinationNodeId = strA004;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        State state = new State();
        state.stateId = strA16;
        state.videoId = str;
        state.eventBus = strA00;
        J2T j2t = (J2T) immutableMapA08.get(AbstractC36434HSp.A00(33));
        CoverImageState coverImageState = new CoverImageState();
        coverImageState.visibility = j2t != null ? j2t.A00 : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        state.coverImageState = coverImageState;
        state.statePlayerOrigin = string;
        state.statePlayerFormat = str2;
        state.videoContainer = strA002;
        state.currentPlayer = playerA00;
        state.defaultPlayer = playerA002;
        state.transitionInfo = transitionInfo;
        immutableMapA08.get("PlayerErrorPluginState");
        PlayerErrorPluginState playerErrorPluginState = new PlayerErrorPluginState();
        playerErrorPluginState.visibility = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        playerErrorPluginState.errorMessage = "NULL";
        playerErrorPluginState.canRetry = false;
        playerErrorPluginState.errorCode = -1;
        playerErrorPluginState.visibilityCount = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        state.playerErrorPlugin = playerErrorPluginState;
        immutableMapA08.get("LoadingSpinnerPluginVisibility");
        LoadingSpinnerPluginState loadingSpinnerPluginState = new LoadingSpinnerPluginState();
        loadingSpinnerPluginState.visibility = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        state.loadingSpinnerPluginState = loadingSpinnerPluginState;
        immutableMapA08.get("SoundTogdgleState");
        SoundToggleState soundToggleState = new SoundToggleState();
        soundToggleState.toggle_status = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        state.soundToggleState = soundToggleState;
        immutableMapA08.get("TVCastingPluginState");
        TVCastPluginState tVCastPluginState = new TVCastPluginState();
        tVCastPluginState.casting_status = "NOT_SET";
        state.tvCastPluginState = tVCastPluginState;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return state;
    }
}
